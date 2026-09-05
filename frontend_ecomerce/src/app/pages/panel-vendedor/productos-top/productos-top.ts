import { Component, inject, OnInit, AfterViewInit, OnDestroy, ChangeDetectorRef, ElementRef, ViewChild, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Chart, registerables } from 'chart.js';

@Component({
  selector: 'app-vend-productos-top',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './productos-top.html',
  styleUrls: ['./resumen-ventas.css'],
})
export class ProductosTopComponent implements OnInit, AfterViewInit, OnDestroy {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  @ViewChild('graficoTop') graficoRef!: ElementRef<HTMLCanvasElement>;

  productos: any[] = [];
  cargando: boolean = true;
  vistaLista: boolean = false;
  idVendedor: number | null = null;
  desde: string = '';
  hasta: string = '';
  private chart: Chart | null = null;

  ngOnInit(): void { this.resolver(); }

  ngAfterViewInit(): void { this.vistaLista = true; this.renderizar(); }

  ngOnDestroy(): void { if (this.chart) this.chart.destroy(); }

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
    if (!this.idVendedor) return;
    this.cargando = true;
    this.cdr.markForCheck();

    let url = `http://localhost:8080/api/vendedor-reportes/${this.idVendedor}/productos-top?limite=10&`;
    if (this.desde) url += `desde=${this.desde}&`;
    if (this.hasta) url += `hasta=${this.hasta}`;

    this.http.get<any[]>(url).subscribe({
      next: (res) => {
        this.productos = res;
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
    if (!this.vistaLista || this.cargando || !this.graficoRef || this.productos.length === 0) return;

    Chart.register(...registerables);
    if (this.chart) this.chart.destroy();

    this.chart = new Chart(this.graficoRef.nativeElement, {
      type: 'bar',
      data: {
        labels: this.productos.map((p) => p.nombre),
        datasets: [{
          label: 'Unidades vendidas',
          data: this.productos.map((p) => p.unidadesVendidas),
          backgroundColor: 'rgba(13, 110, 253, 0.75)',
          borderRadius: 6,
        }],
      },
      options: {
        indexAxis: 'y',
        responsive: true,
        maintainAspectRatio: false,
        plugins: { legend: { position: 'top' } },
        scales: { x: { beginAtZero: true } },
      },
    });
  }
}
