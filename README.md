# E-commerce preparado para AWS

Aplicacion de comercio electronico construida con Angular, Spring Boot y MySQL.
La arquitectura local reproduce los servicios que se utilizaran en AWS:

| Desarrollo local | AWS |
|---|---|
| Angular con Nginx | Amazon S3 + CloudFront |
| Spring Boot en Docker | Amazon ECR + EC2 |
| MySQL 8 en Docker | Amazon RDS for MySQL |
| Adobe S3Mock | Amazon S3 |

## Ejecucion local

Requisitos: Docker Desktop con Docker Compose.

```powershell
Copy-Item .env.example .env
docker compose up -d --build
docker compose ps
```

La aplicacion queda disponible en:

- Frontend: http://localhost:4200
- Backend: http://localhost:8080
- Salud del backend: http://localhost:8080/api/health

Para revisar el backend:

```powershell
docker compose logs -f backend
```

Para detener todo sin borrar los datos:

```powershell
docker compose down
```

## Despliegue en AWS

La configuracion de produccion se encuentra en `.env.aws.example`. Debe copiarse
como `.env.aws` y completarse con los recursos de la cuenta AWS que realizara el
despliegue. No se deben guardar credenciales reales en el repositorio.

Los pasos completos para ECR, EC2, RDS, S3 y CloudFront estan documentados en
[`MIGRACION_AWS.md`](MIGRACION_AWS.md).

## Seguridad

- `.env` y `.env.aws` no deben subirse a GitHub.
- La instancia EC2 debe acceder a S3 mediante un rol IAM, sin claves AWS en archivos.
- Las contrasenas de RDS, JWT y servicios externos deben administrarse mediante
  AWS Secrets Manager, SSM Parameter Store o variables protegidas de la instancia.
