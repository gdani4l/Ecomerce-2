import { Component, inject, OnInit, AfterViewInit, OnDestroy, ChangeDetectorRef, ElementRef, ViewChild, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Chart, registerables } from 'chart.js';

@Component({
  selector: 'app-vend-ganancias',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './ganancias.html',
  styleUrls: ['./resumen-ventas.css'],
})
export class GananciasVendedorComponent implements OnInit, AfterViewInit, OnDestroy {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  @ViewChild('graficoGanancias') graficoRef!: ElementRef<HTMLCanvasElement>;

  datos: any = null;
  cargando: boolean = true;
  vistaLista: boolean = false;
  periodo: 'dia' | 'semana' | 'mes' | 'anio' = 'mes';
  idVendedor: number | null = null;
  private chart: Chart | null = null;

  periodos: { valor: 'dia' | 'semana' | 'mes' | 'anio'; etiqueta: string }[] = [
    { valor: 'dia', etiqueta: 'Día' },
    { valor: 'semana', etiqueta: 'Semana' },
    { valor: 'mes', etiqueta: 'Mes' },
    { valor: 'anio', etiqueta: 'Año' },
  ];

  ngOnInit(): void { this.resolver(); }

  ngAfterViewInit(): void { this.vistaLista = true; this.renderizar(); }

  ngOnDestroy(): void { if (this.chart) this.chart.destroy(); }

  cambiarPeriodo(p: 'dia' | 'semana' | 'mes' | 'anio'): void {
    this.periodo = p;
    if (this.idVendedor) this.cargar();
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

  private cargar(): void {
    this.cargando = true;
    this.cdr.markForCheck();
    this.http.get<any>(`http://localhost:8080/api/vendedor-reportes/${this.idVendedor}/ganancias?periodo=${this.periodo}`).subscribe({
      next: (res) => {
        this.datos = res;
        this.cargando = false;
        this.cdr.detectChanges();
        this.renderizar();
      },
      error: () => { this.cargando = false; this.cdr.markForCheck(); },
    });
  }

  private renderizar(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    if (!this.vistaLista || this.cargando || !this.graficoRef || !this.datos) return;
    if (this.datos.serie.length === 0) return;

    Chart.register(...registerables);
    if (this.chart) this.chart.destroy();

    this.chart = new Chart(this.graficoRef.nativeElement, {
      type: 'line',
      data: {
        labels: this.datos.serie.map((s: any) => s.etiqueta),
        datasets: [{
          label: 'Tu ganancia (90%)',
          data: this.datos.serie.map((s: any) => s.ganancia),
          borderColor: 'rgba(25, 135, 84, 1)',
          backgroundColor: 'rgba(25, 135, 84, 0.15)',
          fill: true,
          tension: 0.3,
          pointRadius: 4,
          pointBackgroundColor: 'rgba(25, 135, 84, 1)',
        }],
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: { position: 'top' },
          tooltip: { callbacks: { label: (ctx) => `Ganancia: S/ ${Number(ctx.parsed.y).toFixed(2)}` } },
        },
        scales: { y: { beginAtZero: true, ticks: { callback: (val) => 'S/ ' + val } } },
      },
    });
  }
}
