import { inject, Injectable, PLATFORM_ID, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { isPlatformBrowser } from '@angular/common';

@Injectable({
  providedIn: 'root',
})
export class CarritoService {
  private http = inject(HttpClient);
  private platformId = inject(PLATFORM_ID);
  private urlApi = '/api/carrito';

  public items = signal<any[]>([]);
  public totalProductos = signal<number>(0);
  private idUsuarioLogueado: number | null = null;
  private usuarioCarritoCargado: number | null = null;
  private cargaEnCurso = false;

  constructor() {
    this.inicializarCarrito();
  }

  private inicializarCarrito(): void {
    if (isPlatformBrowser(this.platformId)) {
      const sesion = localStorage.getItem('usuario_sesion');
      if (sesion) {
        const datos = JSON.parse(sesion);
        this.idUsuarioLogueado = datos.idUsuario;
        this.cargarCarrito();
      }
    }
  }

  public cargarCarrito(): void {
    if (isPlatformBrowser(this.platformId)) {
      const sesion = localStorage.getItem('usuario_sesion');
      if (sesion) {
        const datos = JSON.parse(sesion);
        this.idUsuarioLogueado = datos.idUsuario;
      } else {
        this.idUsuarioLogueado = null;
      }
    }

    if (!this.idUsuarioLogueado) return;
    if (this.usuarioCarritoCargado === this.idUsuarioLogueado || this.cargaEnCurso) return;

    this.cargaEnCurso = true;
    this.http.get<any[]>(`${this.urlApi}/comprador/${this.idUsuarioLogueado}`).subscribe({
      next: (res) => {
        this.items.set(res);
        this.actualizarContadores();
        this.usuarioCarritoCargado = this.idUsuarioLogueado;
        this.cargaEnCurso = false;
      },
      error: () => {
        this.cargaEnCurso = false;
      },
    });
  }

  public agregar(
    idProducto: number,
    cantidad: number,
    onExito?: () => void,
    onError?: (mensaje: string) => void
  ): void {
    if (!this.idUsuarioLogueado) {
      onError?.('Debes iniciar sesión para agregar productos al carrito');
      return;
    }
    this.http
      .post<any[]>(
        `${this.urlApi}/comprador/${this.idUsuarioLogueado}/agregar?idProducto=${idProducto}&cantidad=${cantidad}`,
        {}
      )
      .subscribe({
        next: (res) => {
          this.items.set(res);
          this.actualizarContadores();
          onExito?.();
        },
        error: (err) => {
          const mensaje = err?.error?.error || 'No se pudo agregar el producto al carrito';
          onError?.(mensaje);
        },
      });
  }

  public actualizarCantidad(
    idProducto: number,
    cantidad: number,
    onError?: (mensaje: string) => void
  ): void {
    if (!this.idUsuarioLogueado) return;
    this.http
      .put<any[]>(
        `${this.urlApi}/comprador/${this.idUsuarioLogueado}/actualizar?idProducto=${idProducto}&cantidad=${cantidad}`,
        {}
      )
      .subscribe({
        next: (res) => {
          this.items.set(res);
          this.actualizarContadores();
        },
        error: (err) => {
          const mensaje = err?.error?.error || 'No se pudo actualizar la cantidad';
          onError?.(mensaje);
        },
      });
  }

  public eliminar(idProducto: number): void {
    if (!this.idUsuarioLogueado) return;
    this.http
      .delete<any[]>(`${this.urlApi}/comprador/${this.idUsuarioLogueado}/eliminar/${idProducto}`)
      .subscribe({
        next: (res) => {
          this.items.set(res);
          this.actualizarContadores();
        },
      });
  }

  public limpiarCarritoMemoria(): void {
    this.idUsuarioLogueado = null;
    this.usuarioCarritoCargado = null;
    this.cargaEnCurso = false;
    this.items.set([]);
    this.totalProductos.set(0);
  }

  private actualizarContadores(): void {
    const total = this.items().reduce((acc, item) => acc + item.cantidad, 0);
    this.totalProductos.set(total);
  }
}
