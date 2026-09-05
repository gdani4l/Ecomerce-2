import { Component, inject, OnInit, ChangeDetectorRef, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { Navbar } from '../../components/navbar/navbar';
import { EmptyStateComponent } from '../../components/empty-state/empty-state';

@Component({
  selector: 'app-mis-compras',
  standalone: true,
  imports: [CommonModule, Navbar, EmptyStateComponent],
  templateUrl: './mis-compras.html',
  styleUrls: ['./mis-compras.css'],
})
export class MisComprasComponent implements OnInit {
  private http = inject(HttpClient);
  public router = inject(Router);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  compras: any[] = [];
  cargando: boolean = true;
  expandido: { [key: number]: boolean } = {};
  descargando: number | null = null;

  ngOnInit(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    const sesion = localStorage.getItem('usuario_sesion');
    if (!sesion) {
      this.cargando = false;
      this.router.navigate(['/login']);
      return;
    }
    const datos = JSON.parse(sesion);
    this.http.get<any[]>(`http://localhost:8080/api/compras/usuario/${datos.idUsuario}`).subscribe({
      next: (res) => {
        this.compras = (res || []).filter((c) => c.estado === 'PAGADO');
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: () => {
        this.cargando = false;
        this.cdr.markForCheck();
      },
    });
  }

  get totalGastado(): number {
    return this.compras.reduce((acc, c) => acc + Number(c.total), 0);
  }

  toggleDetalle(idPedido: number): void {
    this.expandido[idPedido] = !this.expandido[idPedido];
    this.cdr.markForCheck();
  }

  manejarErrorImagen(event: Event): void {
    (event.target as HTMLImageElement).src = 'images/tienda/logo.png';
  }

  descargarBoleta(idPedido: number, event: MouseEvent): void {
    event.stopPropagation();
    this.descargando = idPedido;
    this.cdr.markForCheck();

    this.http
      .get(`http://localhost:8080/api/boletas/pedido/${idPedido}/comprador`, { responseType: 'blob' })
      .subscribe({
        next: (blob) => {
          const url = window.URL.createObjectURL(blob);
          const a = document.createElement('a');
          a.href = url;
          a.download = `Boleta-Pedido-${idPedido}.pdf`;
          a.click();
          window.URL.revokeObjectURL(url);
          this.descargando = null;
          this.cdr.markForCheck();
        },
        error: () => {
          this.descargando = null;
          alert('No se pudo descargar la boleta. Si tu compra es reciente, espera unos segundos.');
          this.cdr.markForCheck();
        },
      });
  }

  irAInicio(): void {
    this.router.navigate(['/inicio']);
  }
}
