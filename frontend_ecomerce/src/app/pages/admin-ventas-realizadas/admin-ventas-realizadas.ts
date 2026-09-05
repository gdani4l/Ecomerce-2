import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-admin-ventas-realizadas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-ventas-realizadas.html',
  styleUrls: ['./admin-ventas-realizadas.css'],
})
export class AdminVentasRealizadasComponent implements OnInit {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);

  boletas: any[] = [];
  cargando: boolean = true;
  filtro: string = '';
  descargando: number | null = null;

  ngOnInit(): void {
    this.cargar();
  }

  cargar(): void {
    this.http.get<any[]>('http://localhost:8080/api/boletas/admin').subscribe({
      next: (res) => {
        this.boletas = res;
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: () => {
        this.cargando = false;
        this.cdr.markForCheck();
      },
    });
  }

  get boletasFiltradas(): any[] {
    if (!this.filtro.trim()) return this.boletas;
    const f = this.filtro.toLowerCase();
    return this.boletas.filter(
      (b) =>
        b.serieCorrelativo.toLowerCase().includes(f) ||
        (b.nombreDestinatario || '').toLowerCase().includes(f) ||
        String(b.idPedido).includes(f)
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
          a.download = `Boleta-${boleta.serieCorrelativo}.pdf`;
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
