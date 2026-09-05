import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ProductoCompartidoService {
  private productoSeleccionadoSource = new Subject<any>();
  productoSeleccionado$ = this.productoSeleccionadoSource.asObservable();

  seleccionarProducto(producto: any) {
    this.productoSeleccionadoSource.next(producto);
  }
}