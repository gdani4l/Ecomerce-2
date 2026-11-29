import {
  Component,
  inject,
  ChangeDetectorRef,
  OnInit,
  Output,
  EventEmitter,
  PLATFORM_ID,
  OnDestroy,
} from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { Subject, Subscription, catchError, debounceTime, distinctUntilChanged, of, switchMap } from 'rxjs';
import { ProductoCompartidoService } from '../../services/producto-compartido';
import { CarritoService } from '../../services/carrito/carrito';
import { NotificacionService } from '../../services/notificacion/notificacion.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './navbar.html',
  styleUrls: ['./navbar.css'],
})
export class Navbar implements OnInit, OnDestroy {
  public router = inject(Router);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);
  private http = inject(HttpClient);
  private productoCompartidoService = inject(ProductoCompartidoService);
  public carritoService = inject(CarritoService);
  public notificacionService = inject(NotificacionService);
  private busquedaSubject = new Subject<string>();
  private busquedaSub!: Subscription;

  @Output() buscar = new EventEmitter<string>();

  usuarioNombre: string = 'Usuario';
  esVendedor: boolean = false;
  esAdmin: boolean = false;
  estaLogueado: boolean = false;
  sugerencias: any[] = [];
  mostrarSugerencias: boolean = false;
  desplegarCarrito: boolean = false;

  ngOnInit(): void {
    this.busquedaSub = this.busquedaSubject
      .pipe(
        debounceTime(300),
        distinctUntilChanged(),
        switchMap((termino) => {
          if (termino.length < 2) return of([]);
          return this.http
            .get<any[]>(
              `/api/productos/sugerencias?nombre=${encodeURIComponent(termino)}`
            )
            .pipe(catchError(() => of([])));
        })
      )
      .subscribe((res) => {
        this.sugerencias = res.slice(0, 5);
        this.mostrarSugerencias = this.sugerencias.length > 0;
        this.cdr.markForCheck();
      });

    if (isPlatformBrowser(this.platformId)) {
      const sesion = localStorage.getItem('usuario_sesion');
      if (sesion) {
        const datos = JSON.parse(sesion);
        this.usuarioNombre = datos.primerNombre || 'Usuario';
        const rolesUsuario: string[] = Array.isArray(datos.roles)
          ? datos.roles.map((r: string) => r.toUpperCase())
          : [];
        this.esVendedor = rolesUsuario.includes('VENDEDOR');
        this.esAdmin = rolesUsuario.includes('ADMIN');
        this.estaLogueado = true;
        this.carritoService.cargarCarrito();

        if (this.esAdmin) {
          this.notificacionService.iniciarSondeo();
        }
        this.cdr.markForCheck();
      }
    }
  }

  ngOnDestroy(): void {
    if (this.busquedaSub) this.busquedaSub.unsubscribe();
  }

  onSearch(event: any): void {
    const termino = event.target.value.trim();
    this.buscar.emit(termino);
    this.busquedaSubject.next(termino);
    if (termino.length < 2) {
      this.sugerencias = [];
      this.mostrarSugerencias = false;
      this.cdr.markForCheck();
    }
  }

  seleccionarSugerencia(producto: any): void {
    this.mostrarSugerencias = false;
    this.sugerencias = [];
    this.productoCompartidoService.seleccionarProducto(producto);
    this.router.navigate(['/producto', producto.idProducto]).then(() => {
      if (isPlatformBrowser(this.platformId)) {
        window.scrollTo(0, 0);
      }
    });
    this.cdr.markForCheck();
  }

  ocultarSugerenciasConRetraso(): void {
    setTimeout(() => {
      this.mostrarSugerencias = false;
      this.cdr.markForCheck();
    }, 200);
  }

  toggleCarrito(): void {
    this.desplegarCarrito = !this.desplegarCarrito;
    this.cdr.markForCheck();
  }

  cerrarSesion(): void {
    if (isPlatformBrowser(this.platformId)) {
      localStorage.removeItem('usuario_sesion');
      localStorage.removeItem('token');
    }
    this.estaLogueado = false;
    this.usuarioNombre = 'Usuario';
    this.esVendedor = false;
    this.esAdmin = false;
    this.carritoService.limpiarCarritoMemoria();
    this.notificacionService.detenerSondeo();
    this.router.navigate(['/login']);
    this.cdr.markForCheck();
  }

  onAccionVendedor(): void {
    if (this.esVendedor) {
      this.router.navigate(['/panel-vendedor']);
    } else {
      this.router.navigate(['/registro-vendedor']);
    }
  }

  irAMisCompras(): void {
    this.router.navigate(['/mis-compras']);
  }

  irALogin(): void {
    this.router.navigate(['/login']);
  }

  irARegistro(): void {
    this.router.navigate(['/registro']);
  }

  irPanelControl(): void {
    this.router.navigate(['/panel-control']);
  }
}
