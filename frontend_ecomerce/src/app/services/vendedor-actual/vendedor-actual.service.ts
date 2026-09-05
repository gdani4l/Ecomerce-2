import { inject, Injectable, PLATFORM_ID } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { isPlatformBrowser } from '@angular/common';
import { Observable, of, BehaviorSubject } from 'rxjs';
import { map, tap } from 'rxjs/operators';

@Injectable({
  providedIn: 'root',
})
export class VendedorActualService {
  private http = inject(HttpClient);
  private platformId = inject(PLATFORM_ID);

  private idVendedorCache = new BehaviorSubject<number | null>(null);

  obtenerIdVendedor(): Observable<number | null> {
    if (this.idVendedorCache.value !== null) {
      return of(this.idVendedorCache.value);
    }

    if (!isPlatformBrowser(this.platformId)) {
      return of(null);
    }

    const sesion = localStorage.getItem('usuario_sesion');
    if (!sesion) {
      return of(null);
    }

    const datos = JSON.parse(sesion);
    const idUsuario = datos.idUsuario;

    return this.http
      .get<any>(`http://localhost:8080/api/vendedores/usuario/${idUsuario}`)
      .pipe(
        map((vendedor: any) => {
          const id: number = vendedor.idVendedor || vendedor.id_vendedor;
          this.idVendedorCache.next(id);
          return id;
        })
      );
  }

  obtenerIdVendedorDirecto(): number | null {
    return this.idVendedorCache.value;
  }
}