import { inject, Injectable, signal, PLATFORM_ID } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { isPlatformBrowser } from '@angular/common';

@Injectable({
  providedIn: 'root',
})
export class NotificacionService {
  private http = inject(HttpClient);
  private platformId = inject(PLATFORM_ID);

  public solicitudesPendientes = signal<number>(0);

  private intervalo: any = null;

  public iniciarSondeo(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    this.actualizarPendientes();

    if (!this.intervalo) {
      this.intervalo = setInterval(() => this.actualizarPendientes(), 30000);
    }
  }

  public detenerSondeo(): void {
    if (this.intervalo) {
      clearInterval(this.intervalo);
      this.intervalo = null;
    }
  }

  public actualizarPendientes(): void {
    this.http
      .get<{ pendientes: number }>('http://localhost:8080/api/admin/solicitudes-pendientes/count')
      .subscribe({
        next: (res) => this.solicitudesPendientes.set(res.pendientes ?? 0),
        error: () => {},
      });
  }
}
