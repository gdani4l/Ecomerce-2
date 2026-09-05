import { Component, inject, OnInit, OnDestroy, ChangeDetectorRef, ElementRef, ViewChild, AfterViewInit, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Chart, registerables } from 'chart.js';

interface VentaVendedor {
  idVendedor: number;
  nombreTienda: string;
  totalVendido: number;
  pagoVendedor: number;
  comisionTienda: number;
  unidadesVendidas: number;
}

@Component({
  selector: 'app-admin-dashboard-ventas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-dashboard-ventas.html',
  styleUrls: ['./admin-dashboard-ventas.css']
})
export class AdminDashboardVentasComponent implements OnInit, AfterViewInit, OnDestroy {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  @ViewChild('graficoVentas') graficoRef!: ElementRef<HTMLCanvasElement>;

  ventas: VentaVendedor[] = [];
  cargando: boolean = true;
  vistaListaCargada: boolean = false;
  filtro: string = '';
  private chart: Chart | null = null;

  totalGeneral: number = 0;
  totalPagarVendedores: number = 0;
  totalComisionTienda: number = 0;

  ngOnInit(): void {
    this.cargarVentas();
  }

  ngAfterViewInit(): void {
    this.vistaListaCargada = true;
    this.intentarRenderizarGrafico();
  }

  ngOnDestroy(): void {
    if (this.chart) this.chart.destroy();
  }

  cargarVentas(): void {
    this.http.get<VentaVendedor[]>('http://localhost:8080/api/admin/ventas-por-vendedor').subscribe({
      next: (res) => {
        this.ventas = res;
        this.recalcularTotales();
        this.cargando = false;
        this.cdr.detectChanges();
        this.intentarRenderizarGrafico();
      },
      error: () => {
        this.cargando = false;
        this.cdr.markForCheck();
      }
    });
  }

  get ventasFiltradas(): VentaVendedor[] {
    if (!this.filtro.trim()) return this.ventas;
    const f = this.filtro.toLowerCase();
    return this.ventas.filter(v => v.nombreTienda.toLowerCase().includes(f));
  }

  onFiltroCambio(): void {
    this.recalcularTotales();
    this.intentarRenderizarGrafico();
  }

  private recalcularTotales(): void {
    const lista = this.ventasFiltradas;
    this.totalGeneral = lista.reduce((acc, v) => acc + v.totalVendido, 0);
    this.totalPagarVendedores = lista.reduce((acc, v) => acc + v.pagoVendedor, 0);
    this.totalComisionTienda = lista.reduce((acc, v) => acc + v.comisionTienda, 0);
  }

  private intentarRenderizarGrafico(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    if (!this.vistaListaCargada || this.cargando) return;
    if (!this.graficoRef) return;

    const lista = this.ventasFiltradas;
    Chart.register(...registerables);
    if (this.chart) this.chart.destroy();
    if (lista.length === 0) return;

    this.chart = new Chart(this.graficoRef.nativeElement, {
      type: 'bar',
      data: {
        labels: lista.map(v => v.nombreTienda),
        datasets: [
          {
            label: 'A pagar al vendedor (90%)',
            data: lista.map(v => v.pagoVendedor),
            backgroundColor: 'rgba(13, 110, 253, 0.75)',
            borderRadius: 6
          },
          {
            label: 'Comisión tienda (10%)',
            data: lista.map(v => v.comisionTienda),
            backgroundColor: 'rgba(25, 135, 84, 0.75)',
            borderRadius: 6
          }
        ]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: { position: 'top' },
          tooltip: {
            callbacks: {
              label: (ctx) => `${ctx.dataset.label}: S/ ${Number(ctx.parsed.y).toFixed(2)}`
            }
          }
        },
        scales: {
          x: { stacked: true },
          y: { stacked: true, beginAtZero: true, ticks: { callback: (val) => 'S/ ' + val } }
        }
      }
    });
  }
}
