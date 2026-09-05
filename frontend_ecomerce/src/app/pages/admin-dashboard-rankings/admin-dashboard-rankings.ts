import { Component, inject, OnInit, OnDestroy, AfterViewInit, ChangeDetectorRef, ElementRef, ViewChild, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Chart, registerables } from 'chart.js';

interface ProductoTop {
  idProducto: number;
  nombre: string;
  nombreTienda: string;
  unidadesVendidas: number;
  ingresoTotal: number;
}

interface VentaVendedor {
  idVendedor: number;
  nombreTienda: string;
  totalVendido: number;
  pagoVendedor: number;
  comisionTienda: number;
  unidadesVendidas: number;
}

@Component({
  selector: 'app-admin-dashboard-rankings',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './admin-dashboard-rankings.html',
  styleUrls: ['./admin-dashboard-rankings.css']
})
export class AdminDashboardRankingsComponent implements OnInit, AfterViewInit, OnDestroy {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  @ViewChild('graficoRanking') graficoRef!: ElementRef<HTMLCanvasElement>;

  tab: 'productos' | 'vendedores' = 'productos';
  productos: ProductoTop[] = [];
  vendedores: VentaVendedor[] = [];
  cargando: boolean = true;
  vistaLista: boolean = false;
  private chart: Chart | null = null;

  ngOnInit(): void {
    this.cargar();
  }

  ngAfterViewInit(): void {
    this.vistaLista = true;
    this.renderizar();
  }

  ngOnDestroy(): void {
    if (this.chart) this.chart.destroy();
  }

  cambiarTab(t: 'productos' | 'vendedores'): void {
    this.tab = t;
    this.cdr.detectChanges();
    this.renderizar();
  }

  cargar(): void {
    this.cargando = true;

    this.http.get<ProductoTop[]>('http://localhost:8080/api/admin/productos-top?limite=10').subscribe({
      next: (res) => {
        this.productos = res;
        this.intentarFin();
      },
      error: () => this.intentarFin()
    });
    this.http.get<VentaVendedor[]>('http://localhost:8080/api/admin/ventas-por-vendedor').subscribe({
      next: (res) => {
        this.vendedores = res.filter(v => v.totalVendido > 0).slice(0, 10);
        this.intentarFin();
      },
      error: () => this.intentarFin()
    });
  }

  private cargasPendientes = 2;
  private intentarFin(): void {
    this.cargasPendientes--;
    if (this.cargasPendientes <= 0) {
      this.cargando = false;
      this.cdr.detectChanges();
      this.renderizar();
    }
  }

  private renderizar(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    if (!this.vistaLista || this.cargando || !this.graficoRef) return;

    Chart.register(...registerables);
    if (this.chart) this.chart.destroy();

    let labels: string[] = [];
    let data: number[] = [];
    let label = '';
    let color = '';

    if (this.tab === 'productos') {
      labels = this.productos.map(p => p.nombre);
      data = this.productos.map(p => p.unidadesVendidas);
      label = 'Unidades vendidas';
      color = 'rgba(13, 110, 253, 0.75)';
    } else {
      labels = this.vendedores.map(v => v.nombreTienda);
      data = this.vendedores.map(v => v.totalVendido);
      label = 'Total vendido (S/)';
      color = 'rgba(255, 159, 64, 0.8)';
    }

    if (labels.length === 0) return;

    this.chart = new Chart(this.graficoRef.nativeElement, {
      type: 'bar',
      data: {
        labels,
        datasets: [{ label, data, backgroundColor: color, borderRadius: 6 }]
      },
      options: {
        indexAxis: 'y',
        responsive: true,
        maintainAspectRatio: false,
        plugins: { legend: { position: 'top' } },
        scales: { x: { beginAtZero: true } }
      }
    });
  }
}
