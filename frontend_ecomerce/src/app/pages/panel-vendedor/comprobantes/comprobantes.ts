import { Component, inject, OnInit, ChangeDetectorRef, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-vend-comprobantes',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './comprobantes.html',
  styleUrls: ['./comprobantes.css'],
})
export class ComprobantesVendedorComponent implements OnInit {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  boletas: any[] = [];
  cargando: boolean = true;
  filtro: string = '';
  descargando: number | null = null;
  idVendedor: number | null = null;

  ngOnInit(): void {
    this.resolver();
  }

  private resolver(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    const sesion = localStorage.getItem('usuario_sesion');
    if (!sesion) { this.cargando = false; return; }
    const datos = JSON.parse(sesion);
    this.http.get<any>(`http://localhost:8080/api/vendedores/usuario/${datos.idUsuario}`).subscribe({
      next: (v) => { this.idVendedor = v.idVendedor || v.id_vendedor; this.cargar(); },
      error: () => { this.cargando = false; this.cdr.markForCheck(); },
    });
  }

  cargar(): void {
    this.http.get<any[]>(`http://localhost:8080/api/boletas/vendedor/${this.idVendedor}`).subscribe({
      next: (res) => { this.boletas = res; this.cargando = false; this.cdr.markForCheck(); },
      error: () => { this.cargando = false; this.cdr.markForCheck(); },
    });
  }

  get boletasFiltradas(): any[] {
    if (!this.filtro.trim()) return this.boletas;
    const f = this.filtro.toLowerCase();
    return this.boletas.filter(
      (b) => b.serieCorrelativo.toLowerCase().includes(f) || String(b.idPedido).includes(f)
    );
  }

  descargar(boleta: any): void {
    this.descargando = boleta.idBoleta;
    this.cdr.markForCheck();
    this.http
      .get(`http://localhost:8080/api/boletas/${boleta.idBoleta}/descargar`, { responseType: 'blob' })
      .subscribe({
        next: (blob) => {
          const url = window.URL.createObjectURL(blob);
          const a = document.createElement('a');
          a.href = url;
          a.download = `Venta-${boleta.serieCorrelativo}.pdf`;
          a.click();
          window.URL.revokeObjectURL(url);
          this.descargando = null;
          this.cdr.markForCheck();
        },
        error: () => {
          this.descargando = null;
          this.cdr.markForCheck();
        },
      });
  }
}
