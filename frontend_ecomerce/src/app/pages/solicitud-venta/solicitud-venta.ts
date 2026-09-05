import { Component, inject, OnInit, ChangeDetectorRef, PLATFORM_ID, OnDestroy } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  selector: 'app-solicitud-venta',
  standalone: true,
  imports: [CommonModule, FormsModule, Navbar],
  templateUrl: './solicitud-venta.html',
  styleUrls: ['./solicitud-venta.css'],
})
export class SolicitudVenta implements OnInit, OnDestroy {
  private http = inject(HttpClient);
  public router = inject(Router);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  categorias: any[] = [];
  idVendedor!: number;
  historialSolicitudes: any[] = [];

  nombre: string = '';
  descripcion: string = '';
  idCategoria: string = '';
  precio: number | null = null;
  stock: number | null = null;

  imagenesSeleccionadas: File[] = [];
  previsualizaciones: string[] = [];

  mensajeExito: string = '';
  mensajeError: string = '';
  cargando: boolean = false;

  private timeoutExito: any = null;
  private timeoutError: any = null;

  ngOnInit(): void {
    this.cargarCategorias();
    this.recuperarIdVendedor();
  }

  ngOnDestroy(): void {
    if (this.timeoutExito) clearTimeout(this.timeoutExito);
    if (this.timeoutError) clearTimeout(this.timeoutError);
  }

  cargarCategorias(): void {
    this.http.get<any[]>('http://localhost:8080/api/categorias').subscribe({
      next: (res) => {
        this.categorias = res;
        this.cdr.markForCheck();
      },
    });
  }

  recuperarIdVendedor(): void {
    if (isPlatformBrowser(this.platformId)) {
      const sesion = localStorage.getItem('usuario_sesion');
      if (sesion) {
        const datos = JSON.parse(sesion);
        const idUsuarioLogueado = datos.idUsuario;
        this.http
          .get<any>(`http://localhost:8080/api/vendedores/usuario/${idUsuarioLogueado}`)
          .subscribe({
            next: (vendedor) => {
              this.idVendedor = vendedor.idVendedor || vendedor.id_vendedor;
              this.cargarMisSolicitudes();
              this.cdr.markForCheck();
            },
            error: (err) => {
              this.mensajeError =
                'No se pudieron recuperar los datos de vendedor asociados a tu cuenta.';
              this.programarLimpiarError();
              this.cdr.markForCheck();
            },
          });
      }
    }
  }

  cargarMisSolicitudes(): void {
    if (!this.idVendedor) return;
    this.http.get<any[]>('http://localhost:8080/api/solicitudes/historial').subscribe({
      next: (res) => {
        this.historialSolicitudes = res.filter(sol => sol.idVendedor === this.idVendedor);
        this.cdr.markForCheck();
      }
    });
  }

  onFileSelected(event: any): void {
    const archivos = event.target.files;
    if (!archivos) return;

    const totalActual = this.imagenesSeleccionadas.length + archivos.length;
    if (totalActual > 10) {
      this.mensajeError = 'Solo puedes subir un máximo de 10 imágenes por producto';
      this.programarLimpiarError();
      this.cdr.markForCheck();
      return;
    }

    this.mensajeError = '';
    const PESO_MAX_BYTES = 1024 * 1024 * 2;

    for (let i = 0; i < archivos.length; i++) {
      const archivo = archivos[i];
      if (archivo.size > PESO_MAX_BYTES) {
        this.mensajeError = `Una de las imágenes supera el peso máximo permitido de 2MB`;
        this.programarLimpiarError();
        this.cdr.markForCheck();
        continue;
      }

      const reader = new FileReader();
      reader.onload = (e: any) => {
        const img = new Image();
        img.src = e.target.result;
        img.onload = () => {
          if (img.width > 1000 || img.height > 1000) {
            this.mensajeError = `Una de las imágenes supera las medidas máximas de 1000x1000px (${img.width}x${img.height}px)`;
            this.programarLimpiarError();
            this.cdr.markForCheck();
          } else {
            this.imagenesSeleccionadas.push(archivo);
            this.previsualizaciones.push(e.target.result);
            this.cdr.markForCheck();
          }
        };
      };
      reader.readAsDataURL(archivo);
    }
  }

  eliminarImagen(index: number): void {
    this.imagenesSeleccionadas.splice(index, 1);
    this.previsualizaciones.splice(index, 1);
    this.cdr.markForCheck();
  }

  enviarSolicitud(): void {
    if (!this.nombre || !this.idCategoria || !this.precio || !this.stock || !this.descripcion) {
      this.mensajeError = 'Por favor, completa todos los campos requeridos';
      this.programarLimpiarError();
      return;
    }

    if (this.imagenesSeleccionadas.length === 0) {
      this.mensajeError = 'Debes subir al menos una imagen válida para el producto';
      this.programarLimpiarError();
      return;
    }

    this.cargando = true;
    this.mensajeError = '';
    this.mensajeExito = '';

    const formData = new FormData();
    formData.append('idVendedor', this.idVendedor.toString());
    formData.append('idCategoria', this.idCategoria);
    formData.append('nombre', this.nombre);
    formData.append('descripcion', this.descripcion);
    formData.append('precio', this.precio.toString());
    formData.append('stock', this.stock.toString());

    this.imagenesSeleccionadas.forEach((archivo) => {
      formData.append('fotos', archivo);
    });

    this.http.post('http://localhost:8080/api/solicitudes/registrar', formData).subscribe({
      next: () => {
        this.mensajeExito = 'Solicitud de venta registrada de forma exitosa';
        this.nombre = '';
        this.descripcion = '';
        this.idCategoria = '';
        this.precio = null;
        this.stock = null;
        this.imagenesSeleccionadas = [];
        this.previsualizaciones = [];
        this.cargando = false;
        this.cargarMisSolicitudes();
        this.cdr.markForCheck();
        this.programarLimpiarExito();
      },
      error: (err) => {
        this.mensajeError =
          err.error?.error || 'Ocurrió un error inesperado al procesar la solicitud';
        this.cargando = false;
        this.cdr.markForCheck();
        this.programarLimpiarError();
      },
    });
  }

  private programarLimpiarExito(): void {
    if (this.timeoutExito) clearTimeout(this.timeoutExito);
    this.timeoutExito = setTimeout(() => {
      this.mensajeExito = '';
      this.cdr.markForCheck();
    }, 4000);
  }

  private programarLimpiarError(): void {
    if (this.timeoutError) clearTimeout(this.timeoutError);
    this.timeoutError = setTimeout(() => {
      this.mensajeError = '';
      this.cdr.markForCheck();
    }, 4000);
  }
}