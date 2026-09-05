import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  selector: 'app-solicitudes-de-venta',
  standalone: true,
  imports: [CommonModule, Navbar],
  templateUrl: './solicitudes-de-venta.html',
  styleUrls: ['./solicitudes-de-venta.css']
})
export class SolicitudesDeVenta implements OnInit {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);

  solicitudes: any[] = [];
  categorias: any[] = [];
  solicitudSeleccionada: any = null;
  mostrarModal: boolean = false;
  vistaHistorial: boolean = false;

  mensajeExito: string = '';
  mensajeError: string = '';

  ngOnInit(): void {
    this.cargarCategorias();
    this.cargarSolicitudes();
  }

  cargarCategorias(): void {
    this.http.get<any[]>('http://localhost:8080/api/categorias').subscribe({
      next: (res) => {
        this.categorias = res;
        this.cdr.markForCheck();
      }
    });
  }

  cargarSolicitudes(): void {
    const url = this.vistaHistorial 
      ? 'http://localhost:8080/api/solicitudes/historial' 
      : 'http://localhost:8080/api/solicitudes/pendientes';

    this.http.get<any[]>(url).subscribe({
      next: (res) => {
        this.solicitudes = res;
        this.cdr.markForCheck();
      },
      error: () => {
        this.mensajeError = 'Error al cargar el listado de solicitudes.';
        this.cdr.markForCheck();
      }
    });
  }

  cambiarVista(verHistorial: boolean): void {
    this.vistaHistorial = verHistorial;
    this.cargarSolicitudes();
  }

  obtenerNombreCategoria(idCategoria: number): string {
    const categoria = this.categorias.find(c => c.idCategoria === idCategoria);
    return categoria ? categoria.nombre : 'Sin Categoría';
  }

  abrirDetalles(solicitud: any): void {
    this.solicitudSeleccionada = solicitud;
    this.mostrarModal = true;
    this.cdr.markForCheck();
  }

  cerrarModal(): void {
    this.solicitudSeleccionada = null;
    this.mostrarModal = false;
    this.cdr.markForCheck();
  }

  moderarSolicitud(estado: 'APROBADO' | 'RECHAZADO'): void {
    if (!this.solicitudSeleccionada) return;

    const id = this.solicitudSeleccionada.idSolicitud;

    this.http.put(`http://localhost:8080/api/solicitudes/${id}/estado`, { estado }).subscribe({
      next: () => {
        this.mensajeExito = `La solicitud ha sido ${estado.toLowerCase()} de forma correcta.`;
        this.mensajeError = '';
        this.cerrarModal();
        this.cargarSolicitudes();
        setTimeout(() => {
          this.mensajeExito = '';
          this.cdr.markForCheck();
        }, 4000);
      },
      error: (err) => {
        this.mensajeError = err.error?.error || 'Error al procesar la moderación.';
        this.cdr.markForCheck();
      }
    });
  }
}