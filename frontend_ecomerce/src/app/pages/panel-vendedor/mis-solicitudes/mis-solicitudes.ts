import { Component, inject, OnInit, ChangeDetectorRef, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-mis-solicitudes',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './mis-solicitudes.html',
  styleUrls: ['./mis-solicitudes.css'],
})
export class MisSolicitudesComponent implements OnInit {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);

  solicitudes: any[] = [];
  cargando: boolean = true;
  filtro: string = '';
  filtroEstado: string = 'TODOS';
  idVendedor: number | null = null;

  ngOnInit(): void {
    this.recuperarIdVendedor();
  }

  recuperarIdVendedor(): void {
    if (!isPlatformBrowser(this.platformId)) return;
    const sesion = localStorage.getItem('usuario_sesion');
    if (!sesion) {
      this.cargando = false;
      return;
    }
    const datos = JSON.parse(sesion);
    this.http.get<any>(`http://localhost:8080/api/vendedores/usuario/${datos.idUsuario}`).subscribe({
      next: (vendedor) => {
        this.idVendedor = vendedor.idVendedor || vendedor.id_vendedor;
        this.cargarSolicitudes();
      },
      error: () => {
        this.cargando = false;
        this.cdr.markForCheck();
      },
    });
  }

  cargarSolicitudes(): void {
    this.http.get<any[]>('http://localhost:8080/api/solicitudes/historial').subscribe({
      next: (res) => {
        this.solicitudes = res.filter((s) => s.idVendedor === this.idVendedor);
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: () => {
        this.cargando = false;
        this.cdr.markForCheck();
      },
    });
  }

  get solicitudesFiltradas(): any[] {
    let lista = this.solicitudes;
    if (this.filtroEstado !== 'TODOS') {
      lista = lista.filter((s) => s.estado === this.filtroEstado);
    }
    if (this.filtro.trim()) {
      const f = this.filtro.toLowerCase();
      lista = lista.filter((s) => s.nombre.toLowerCase().includes(f));
    }
    return lista;
  }
}
