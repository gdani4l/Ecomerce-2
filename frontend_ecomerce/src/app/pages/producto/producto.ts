import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { ActivatedRoute, Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { CarritoService } from '../../services/carrito/carrito';
import { Navbar } from '../../components/navbar/navbar';
import { AlertService } from '../../services/alert/service';

@Component({
  selector: 'app-producto',
  standalone: true,
  imports: [CommonModule, Navbar],
  templateUrl: './producto.html',
  styleUrls: ['./producto.css'],
})
export class ProductoComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private http = inject(HttpClient);
  public router = inject(Router);
  private carritoService = inject(CarritoService);
  private alertService = inject(AlertService);
  private platformId = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  producto: any = null;
  imagenSeleccionada: string = '';
  mostrarAlerta: boolean = false;
  relacionados: any[] = [];
  cargando: boolean = true;

  ngOnInit(): void {
    this.route.params.subscribe((params) => {
      const id = params['id'];
      if (id) {
        this.cargarProducto(Number(id));
      }
    });
  }

  cargarProducto(id: number): void {
    this.cargando = true;
    this.producto = null;
    this.relacionados = [];
    this.cdr.markForCheck();

    this.http.get<any>(`http://localhost:8080/api/productos/detalle/${id}`).subscribe({
      next: (res) => {
        this.producto = res;
        if (this.producto.imagenes && this.producto.imagenes.length > 0) {
          this.imagenSeleccionada = this.producto.imagenes[0];
        }
        this.cargando = false;
        this.cdr.markForCheck();
        this.cargarRelacionados();
      },
      error: () => {
        this.cargando = false;
        this.cdr.markForCheck();
      },
    });
  }

  cargarRelacionados(): void {
    if (!this.producto?.idCategoria) return;
    this.http.get<any[]>('http://localhost:8080/api/productos/inicio').subscribe({
      next: (res) => {
        this.relacionados = res
          .filter(
            (p) =>
              p.idCategoria === this.producto.idCategoria &&
              p.idProducto !== this.producto.idProducto
          )
          .slice(0, 4);
        this.cdr.markForCheck();
      },
    });
  }

  seleccionarImagen(img: string): void {
    this.imagenSeleccionada = img;
    this.cdr.markForCheck();
  }

  irAProducto(idProducto: number): void {
    this.router.navigate(['/producto', idProducto]).then(() => {
      if (isPlatformBrowser(this.platformId)) {
        window.scrollTo(0, 0);
      }
    });
  }

  obtenerImagenRelacionado(p: any): string {
    if (p.imagenes && p.imagenes.length > 0) {
      return p.imagenes[0].urlImagen;
    }
    return 'images/tienda/logo.png';
  }

  manejarErrorImagen(event: Event): void {
    (event.target as HTMLImageElement).src = 'images/tienda/logo.png';
  }

  agregarAlCarrito(): void {
    let autenticado = false;
    if (isPlatformBrowser(this.platformId)) {
      autenticado = !!localStorage.getItem('usuario_sesion');
    }

    if (!autenticado) {
      this.mostrarAlerta = true;
      this.cdr.markForCheck();
      return;
    }

    this.carritoService.agregar(
      this.producto.idProducto,
      1,
      () => {
        this.alertService.mostrar(
          `${this.producto.nombre} se agregó al carrito. Ajusta la cantidad desde el carrito.`,
          'exito'
        );
      },
      (mensaje: string) => {
        this.alertService.mostrar(mensaje, 'alerta');
      }
    );
  }

  agregarRelacionado(p: any): void {
    let autenticado = false;
    if (isPlatformBrowser(this.platformId)) {
      autenticado = !!localStorage.getItem('usuario_sesion');
    }
    if (!autenticado) {
      this.mostrarAlerta = true;
      this.cdr.markForCheck();
      return;
    }
    this.carritoService.agregar(
      p.idProducto,
      1,
      () => this.alertService.mostrar(`${p.nombre} se agregó al carrito`, 'exito'),
      (mensaje: string) => this.alertService.mostrar(mensaje, 'alerta')
    );
  }

  irALogin(): void {
    this.router.navigate(['/login']);
  }

  irAInicio(): void {
    this.router.navigate(['/inicio']);
  }
}
