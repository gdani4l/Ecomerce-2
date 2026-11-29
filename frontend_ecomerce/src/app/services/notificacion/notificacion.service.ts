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
  private solicitudEnCurso = false;

  public iniciarSondeo(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    if (this.intervalo) return;

    this.actualizarPendientes();
    this.intervalo = setInterval(() => this.actualizarPendientes(), 30000);
  }

  public detenerSondeo(): void {
    if (this.intervalo) {
      clearInterval(this.intervalo);
      this.intervalo = null;
    }
  }

  public actualizarPendientes(): void {
    if (this.solicitudEnCurso) return;

    this.solicitudEnCurso = true;
    this.http
      .get<{ pendientes: number }>('/api/admin/solicitudes-pendientes/count')
      .subscribe({
        next: (res) => {
          this.solicitudesPendientes.set(res.pendientes ?? 0);
          this.solicitudEnCurso = false;
        },
        error: () => {
          this.solicitudEnCurso = false;
        },
      });
  }
}
