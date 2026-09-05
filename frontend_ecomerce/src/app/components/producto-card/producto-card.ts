import { Component, Input, inject } from '@angular/core';
import { CurrencyPipe } from '@angular/common';
import { Router } from '@angular/router';
import { ProductoCard } from '../../services/producto/producto';
import { CarritoService } from '../../services/carrito/carrito';
import { AlertService } from '../../services/alert/service';

@Component({
  selector: 'app-producto-card',
  standalone: true,
  imports: [CurrencyPipe],
  templateUrl: './producto-card.html',
  styleUrls: ['./producto-card.css'],
})
export class ProductoCardComponent {
  public carritoService = inject(CarritoService);
  private alertService = inject(AlertService);
  public router = inject(Router);

  @Input({ required: true }) producto!: ProductoCard;

  manejarErrorImagen(event: Event) {
    const elemento = event.target as HTMLImageElement;
    elemento.src = 'images/tienda/logo.png';
  }

  agregarAlCarrito(): void {
    this.carritoService.agregar(
      this.producto.idProducto,
      1,
      () => {
        this.alertService.mostrar(`${this.producto.nombre} se agregó al carrito`, 'exito');
      },
      (mensaje: string) => {
        this.alertService.mostrar(mensaje, 'alerta');
      }
    );
  }

  verDetalle(idProducto: number): void {
    this.router.navigate(['/producto', idProducto]).then(() => {
      window.scrollTo(0, 0);
    });
  }
}
