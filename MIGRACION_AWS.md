# Migracion del e-commerce a AWS

Esta version separa la aplicacion en componentes equivalentes a la arquitectura final:

- Angular se comunica usando rutas relativas `/api`. Localmente Nginx o el proxy de Angular las envia al backend. En AWS, CloudFront debe dirigir `/api/*` al origen del backend.
- Spring Boot se ejecuta como contenedor Docker.
- MySQL local representa la futura instancia Amazon RDS for MySQL.
- Adobe S3Mock representa Amazon S3 durante el desarrollo local.
- S3Mock crea automaticamente el bucket local y no requiere cuenta, licencia ni credenciales reales.
- Las imagenes nuevas se guardan mediante `ImageStoragePort`; el proveedor predeterminado es S3.
- Cloudinary sigue disponible temporalmente usando `STORAGE_PROVIDER=cloudinary`.

## 1. Requisitos locales

- Docker Desktop con Docker Compose.
- Puertos libres: `4200`, `8080`, `3307` y `9090`.
- Opcionalmente Java 21, Maven Wrapper y Node.js 20 para ejecutar frontend y backend fuera de Docker.

## 2. Preparar las variables

Desde PowerShell, en la raiz del proyecto:

```powershell
Copy-Item .env.example .env
```

Si `.env` ya existe, no lo sobrescriba. Complete como minimo `JWT_SECRET`. Las integraciones de correo, API Peru y Niubiz pueden quedar vacias mientras no se prueben esos flujos.

S3Mock crea por defecto este bucket local:

```dotenv
S3_BUCKET=ecommerce-images
```

## 3. Ejecutar toda la arquitectura local con Docker

Validar la configuracion:

```powershell
docker compose config
```

Construir e iniciar todos los servicios:

```powershell
docker compose up -d --build
```

Comprobar su estado:

```powershell
docker compose ps
docker compose logs -f backend
```

Direcciones locales:

| Servicio | Direccion |
|---|---|
| Angular | http://localhost:4200 |
| Backend | http://localhost:8080 |
| Salud del backend | http://localhost:8080/api/health |
| API de S3Mock | http://localhost:9090 |
| MySQL desde Windows | `localhost:3307` |

Probar el backend desde PowerShell:

```powershell
Invoke-RestMethod http://localhost:8080/api/health
```

Debe responder:

```json
{"status":"UP"}
```

La primera inicializacion de MySQL importa `init-db/backup.sql`. Los inicios posteriores conservan la base en el volumen `mysql_data`.

Detener los contenedores sin borrar datos:

```powershell
docker compose down
```

Para reiniciar completamente los datos locales se pueden borrar los volumenes. Este comando elimina la base MySQL y los objetos de S3Mock creados localmente:

```powershell
docker compose down -v
docker compose up -d --build
```

## 4. Ejecutar en modo desarrollo sin contenerizar Angular y Spring Boot

Iniciar solamente MySQL y S3Mock:

```powershell
docker compose up -d db_ecommerce s3mock
```

En una terminal PowerShell para Spring Boot:

```powershell
$env:AWS_ACCESS_KEY_ID="local-access-key"
$env:AWS_SECRET_ACCESS_KEY="local-secret-key"
$env:AWS_REGION="us-east-1"
$env:AWS_S3_ENDPOINT="http://localhost:9090"
$env:AWS_S3_PATH_STYLE="true"
$env:S3_BUCKET="ecommerce-images"
$env:S3_PUBLIC_BASE_URL="http://localhost:9090/ecommerce-images"
$env:STORAGE_PROVIDER="s3"
$env:JWT_SECRET="clave-local-de-al-menos-32-caracteres"
Set-Location backend_ecomerce
.\mvnw.cmd spring-boot:run
```

En otra terminal para Angular:

```powershell
Set-Location frontend_ecomerce
npm ci
npm start
```

`npm start` usa `proxy.conf.json`; por eso las llamadas `/api` se envian a `http://localhost:8080` sin escribir esa direccion en cada componente.

## 5. Verificaciones antes de migrar

Backend:

```powershell
Set-Location backend_ecomerce
.\mvnw.cmd test
```

Frontend:

```powershell
Set-Location frontend_ecomerce
npm run build
```

Pruebas funcionales recomendadas:

1. Iniciar sesion como comprador.
2. Registrar el mismo usuario como vendedor.
3. Crear una solicitud con una imagen.
4. Confirmar que la URL guardada apunta a `http://localhost:9090/ecommerce-images/productos/`.
5. Aprobar la solicitud como administrador.
6. Abrir el producto y comprobar que carga la imagen desde S3Mock.

## 6. Correspondencia con AWS

| Local | AWS |
|---|---|
| Contenedor `backend` | Docker en EC2, o posteriormente ECS |
| Imagen construida localmente | Amazon ECR |
| `db_ecommerce` | Amazon RDS for MySQL |
| Adobe S3Mock | Amazon S3 |
| Nginx del frontend | S3 + CloudFront |
| Variables `.env` | Secrets Manager o SSM Parameter Store |

## 7. Variables del backend en AWS

La instancia EC2 debe usar un rol IAM con permisos sobre el bucket; no se deben colocar `AWS_ACCESS_KEY_ID` ni `AWS_SECRET_ACCESS_KEY` dentro de EC2.

```dotenv
SPRING_DATASOURCE_URL=jdbc:mysql://ENDPOINT_RDS:3306/db_ecomerce?useSSL=true&serverTimezone=UTC
SPRING_DATASOURCE_USERNAME=usuario_rds
SPRING_DATASOURCE_PASSWORD=secreto
SPRING_JPA_HIBERNATE_DDL_AUTO=validate

STORAGE_PROVIDER=s3
AWS_REGION=us-east-1
AWS_S3_PATH_STYLE=false
S3_BUCKET=nombre-bucket-imagenes
S3_PUBLIC_BASE_URL=https://DOMINIO_CLOUDFRONT_IMAGENES

APP_FRONTEND_URL=https://DOMINIO_FRONTEND
APP_CORS_ALLOWED_ORIGINS=https://DOMINIO_FRONTEND
JWT_SECRET=secreto-largo
APIPERU_TOKEN=token
```

En AWS no se define `AWS_S3_ENDPOINT`; el SDK utilizara automaticamente el endpoint real de S3.

Permisos IAM minimos para subir imagenes:

```json
{
  "Version": "2012-10-17",
  "Statement": [
    {
      "Effect": "Allow",
      "Action": ["s3:PutObject"],
      "Resource": "arn:aws:s3:::NOMBRE_BUCKET/productos/*"
    }
  ]
}
```

## 8. Publicar el backend en ECR

Variables de ejemplo:

```powershell
$AwsRegion="us-east-1"
$AwsAccountId="123456789012"
$Repository="ecommerce-backend"
```

Crear el repositorio:

```powershell
aws ecr create-repository --repository-name $Repository --region $AwsRegion
```

Autenticar Docker, construir y subir:

```powershell
aws ecr get-login-password --region $AwsRegion | docker login --username AWS --password-stdin "$AwsAccountId.dkr.ecr.$AwsRegion.amazonaws.com"
docker build -t $Repository ./backend_ecomerce
docker tag "${Repository}:latest" "$AwsAccountId.dkr.ecr.$AwsRegion.amazonaws.com/${Repository}:latest"
docker push "$AwsAccountId.dkr.ecr.$AwsRegion.amazonaws.com/${Repository}:latest"
```

La EC2 descarga esta imagen y ejecuta el contenedor con las variables de produccion. Para una primera entrega academica puede usarse Docker directamente en EC2; ECS puede añadirse posteriormente si se requiere orquestacion.

## 9. Publicar Angular en S3

Compilar:

```powershell
Set-Location frontend_ecomerce
npm ci
npm run build
```

Subir el resultado:

```powershell
aws s3 sync .\dist\frontend_ecomerce\browser "s3://NOMBRE_BUCKET_FRONTEND" --delete
```

CloudFront debe tener:

- Origen predeterminado: bucket S3 del frontend.
- Comportamiento `/api/*`: Application Load Balancer o dominio del backend.
- Redireccion de HTTP a HTTPS.
- Respuesta de SPA para rutas de Angular: devolver `/index.html` ante 403/404.

Después de una actualización del frontend:

```powershell
aws cloudfront create-invalidation --distribution-id ID_DISTRIBUCION --paths "/*"
```

## 10. Migrar MySQL a RDS

Después de crear RDS y autorizar temporalmente la conexion desde el equipo o desde EC2:

```powershell
mysql -h ENDPOINT_RDS -P 3306 -u USUARIO_RDS -p db_ecomerce < .\init-db\backup.sql
```

En la arquitectura final, el grupo de seguridad de RDS debe permitir el puerto 3306 solamente desde el grupo de seguridad del backend, no desde Internet.

## 11. Seguridad del repositorio

`.env` no debe permanecer versionado. Como ya estuvo agregado al repositorio, ejecutar una vez:

```powershell
git rm --cached .env
git add .gitignore .env.example
```

El comando no borra el archivo local, solamente deja de rastrearlo. Si alguna credencial fue enviada a GitHub, debe regenerarse; eliminarla de un commit nuevo no invalida copias existentes en el historial.

