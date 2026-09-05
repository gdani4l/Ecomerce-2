import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

interface ProductoAdmin {
  idProducto: number;
  nombre: string;
  nombreTienda: string;
  precio: number;
  stock: number;
  estado: string;
  imagenes: { urlImagen: string }[];
}

@Component({
  selector: 'app-admin-productos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-productos.html',
  styleUrls: ['./admin-productos.css']
})
export class AdminProductosComponent implements OnInit {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);

  productos: ProductoAdmin[] = [];
  cargando: boolean = true;
  filtro: string = '';
  filtroEstado: string = 'TODOS';
  mensaje: string = '';
  tipoMensaje: 'exito' | 'error' = 'exito';

  ngOnInit(): void {
    this.cargarProductos();
  }

  cargarProductos(): void {
    this.cargando = true;
    this.http.get<ProductoAdmin[]>('http://localhost:8080/api/admin/productos').subscribe({
      next: (res) => {
        this.productos = res;
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: () => {
        this.cargando = false;
        this.mostrarMensaje('No se pudieron cargar los productos', 'error');
      }
    });
  }

  get productosFiltrados(): ProductoAdmin[] {
    let lista = this.productos;
    if (this.filtroEstado !== 'TODOS') {
      lista = lista.filter(p => p.estado === this.filtroEstado);
    }
    if (this.filtro.trim()) {
      const f = this.filtro.toLowerCase();
      lista = lista.filter(p =>
        p.nombre.toLowerCase().includes(f) ||
        (p.nombreTienda || '').toLowerCase().includes(f)
      );
    }
    return lista;
  }

  cambiarDisponibilidad(producto: ProductoAdmin): void {
    const nuevoEstado = producto.estado === 'DISPONIBLE' ? 'NO_DISPONIBLE' : 'DISPONIBLE';
    this.http.put(`http://localhost:8080/api/admin/productos/${producto.idProducto}/estado`, { estado: nuevoEstado })
      .subscribe({
        next: () => {
          producto.estado = nuevoEstado;
          this.mostrarMensaje(
            `"${producto.nombre}" ahora está ${nuevoEstado === 'DISPONIBLE' ? 'disponible' : 'no disponible'}`,
            'exito'
          );
          this.cdr.markForCheck();
        },
        error: () => {
          this.mostrarMensaje('No se pudo cambiar la disponibilidad', 'error');
        }
      });
  }

  manejarErrorImagen(event: Event): void {
    (event.target as HTMLImageElement).src = 'images/tienda/logo.png';
  }

  private mostrarMensaje(texto: string, tipo: 'exito' | 'error'): void {
    this.mensaje = texto;
    this.tipoMensaje = tipo;
    this.cdr.markForCheck();
    setTimeout(() => {
      this.mensaje = '';
      this.cdr.markForCheck();
    }, 3500);
  }
}
