import { Component, inject, OnInit, ChangeDetectorRef, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-vend-historial-ventas',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './historial-ventas.html',
  styleUrls: ['./resumen-ventas.css'],
})
export class HistorialVentasComponent implements OnInit {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  ventas: any[] = [];
  cargando: boolean = true;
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

  private cargar(): void {
    this.http.get<any[]>(`http://localhost:8080/api/vendedor-reportes/${this.idVendedor}/historial`).subscribe({
      next: (res) => { this.ventas = res; this.cargando = false; this.cdr.markForCheck(); },
      error: () => { this.cargando = false; this.cdr.markForCheck(); },
    });
  }
}
