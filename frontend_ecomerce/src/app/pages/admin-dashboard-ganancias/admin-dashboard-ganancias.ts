import { Component, inject, OnInit, OnDestroy, AfterViewInit, ChangeDetectorRef, ElementRef, ViewChild, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Chart, registerables } from 'chart.js';

interface PuntoSerie {
  etiqueta: string;
  comision: number;
  ventas: number;
}

interface Ganancias {
  comisionTotal: number;
  ventasTotales: number;
  pedidosPagados: number;
  serie: PuntoSerie[];
}

@Component({
  selector: 'app-admin-dashboard-ganancias',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './admin-dashboard-ganancias.html',
  styleUrls: ['./admin-dashboard-ganancias.css']
})
export class AdminDashboardGananciasComponent implements OnInit, AfterViewInit, OnDestroy {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  @ViewChild('graficoGanancias') graficoRef!: ElementRef<HTMLCanvasElement>;

  datos: Ganancias | null = null;
  cargando: boolean = true;
  periodo: 'dia' | 'semana' | 'mes' | 'anio' = 'mes';
  vistaLista: boolean = false;
  private chart: Chart | null = null;

  periodos: { valor: 'dia' | 'semana' | 'mes' | 'anio'; etiqueta: string }[] = [
    { valor: 'dia', etiqueta: 'Día' },
    { valor: 'semana', etiqueta: 'Semana' },
    { valor: 'mes', etiqueta: 'Mes' },
    { valor: 'anio', etiqueta: 'Año' }
  ];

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

  cambiarPeriodo(p: 'dia' | 'semana' | 'mes' | 'anio'): void {
    this.periodo = p;
    this.cargar();
  }

  cargar(): void {
    this.cargando = true;
    this.cdr.markForCheck();
    this.http.get<Ganancias>(`http://localhost:8080/api/admin/ganancias?periodo=${this.periodo}`).subscribe({
      next: (res) => {
        this.datos = res;
        this.cargando = false;
        this.cdr.detectChanges();
        this.renderizar();
      },
      error: () => {
        this.cargando = false;
        this.cdr.markForCheck();
      }
    });
  }

  private renderizar(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    if (!this.vistaLista || this.cargando || !this.graficoRef || !this.datos) return;

    Chart.register(...registerables);
    if (this.chart) this.chart.destroy();
    if (this.datos.serie.length === 0) return;

    this.chart = new Chart(this.graficoRef.nativeElement, {
      type: 'line',
      data: {
        labels: this.datos.serie.map(s => s.etiqueta),
        datasets: [
          {
            label: 'Comisión de la tienda (10%)',
            data: this.datos.serie.map(s => s.comision),
            borderColor: 'rgba(25, 135, 84, 1)',
            backgroundColor: 'rgba(25, 135, 84, 0.15)',
            fill: true,
            tension: 0.3,
            pointRadius: 4,
            pointBackgroundColor: 'rgba(25, 135, 84, 1)'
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
              label: (ctx) => `Comisión: S/ ${Number(ctx.parsed.y).toFixed(2)}`
            }
          }
        },
        scales: {
          y: { beginAtZero: true, ticks: { callback: (val) => 'S/ ' + val } }
        }
      }
    });
  }
}
