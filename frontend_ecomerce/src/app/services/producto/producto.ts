import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface ProductoImagen {
  idImagen: number;
  urlImagen: string;
}

export interface ProductoCard {
  idProducto: number;
  idVendedor: number;
  idCategoria: number;
  nombre: string;
  descripcion: string;
  precio: number;
  stock: number;
  estado: string;
  imagenes: ProductoImagen[];
}

@Injectable({
  providedIn: 'root'
})
export class ProductoService {
  private http = inject(HttpClient);
  private apiUrl = 'http://localhost:8080/api/productos/inicio';

  obtenerProductosInicio(): Observable<ProductoCard[]> {
    return this.http.get<ProductoCard[]>(this.apiUrl);
  }
}