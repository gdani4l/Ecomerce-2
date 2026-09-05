import { Component, inject, OnInit, AfterViewInit, OnDestroy, ChangeDetectorRef, ElementRef, ViewChild, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Chart, registerables } from 'chart.js';

@Component({
  selector: 'app-vend-resumen-ventas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './resumen-ventas.html',
  styleUrls: ['./resumen-ventas.css'],
})
export class ResumenVentasComponent implements OnInit, AfterViewInit, OnDestroy {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  @ViewChild('graficoResumen') graficoRef!: ElementRef<HTMLCanvasElement>;

  resumen: any = null;
  cargando: boolean = true;
  vistaLista: boolean = false;
  idVendedor: number | null = null;
  desde: string = '';
  hasta: string = '';
  private chart: Chart | null = null;

  ngOnInit(): void {
    this.resolver();
  }

  ngAfterViewInit(): void {
    this.vistaLista = true;
    this.renderizar();
  }

  ngOnDestroy(): void {
    if (this.chart) this.chart.destroy();
  }

  private resolver(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    const sesion = localStorage.getItem('usuario_sesion');
    if (!sesion) {
      this.cargando = false;
      return;
    }
    const datos = JSON.parse(sesion);
    this.http.get<any>(`http://localhost:8080/api/vendedores/usuario/${datos.idUsuario}`).subscribe({
      next: (v) => {
        this.idVendedor = v.idVendedor || v.id_vendedor;
        this.cargar();
      },
      error: () => { this.cargando = false; this.cdr.markForCheck(); },
    });
  }

  cargar(): void {
    if (!this.idVendedor) return;
    this.cargando = true;
    this.cdr.markForCheck();

    let url = `http://localhost:8080/api/vendedor-reportes/${this.idVendedor}/resumen?`;
    if (this.desde) url += `desde=${this.desde}&`;
    if (this.hasta) url += `hasta=${this.hasta}`;

    this.http.get<any>(url).subscribe({
      next: (res) => {
        this.resumen = res;
        this.cargando = false;
        this.cdr.detectChanges();
        this.renderizar();
      },
      error: () => { this.cargando = false; this.cdr.markForCheck(); },
    });
  }

  limpiarFiltros(): void {
    this.desde = '';
    this.hasta = '';
    this.cargar();
  }

  private renderizar(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    if (!this.vistaLista || this.cargando || !this.graficoRef || !this.resumen) return;

    Chart.register(...registerables);
    if (this.chart) this.chart.destroy();
    if (this.resumen.totalVendido <= 0) return;

    this.chart = new Chart(this.graficoRef.nativeElement, {
      type: 'doughnut',
      data: {
        labels: ['Tu ganancia (90%)', 'Comisión tienda (10%)'],
        datasets: [{
          data: [this.resumen.gananciaNeta, this.resumen.comisionTienda],
          backgroundColor: ['rgba(25, 135, 84, 0.85)', 'rgba(220, 53, 69, 0.8)'],
        }],
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: { position: 'bottom' },
          tooltip: {
            callbacks: { label: (ctx) => `${ctx.label}: S/ ${Number(ctx.parsed).toFixed(2)}` },
          },
        },
      },
    });
  }
}
