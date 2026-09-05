import { Component, inject, OnInit, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Subscription } from 'rxjs';
import { Navbar } from '../../components/navbar/navbar';
import { ProductoCompartidoService } from '../../services/producto-compartido';
import { AlertComponent } from '../../components/alert/alert';
import { ProductoCardComponent } from '../../components/producto-card/producto-card';
import { EmptyStateComponent } from '../../components/empty-state/empty-state';

@Component({
  selector: 'app-inicio',
  standalone: true,
  imports: [CommonModule, FormsModule, Navbar, AlertComponent, ProductoCardComponent, EmptyStateComponent],
  templateUrl: './inicio.html',
  styleUrls: ['./inicio.css'],
})
export class Inicio implements OnInit, OnDestroy {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);
  private productoCompartidoService = inject(ProductoCompartidoService);
  private sub!: Subscription;

  productos: any[] = [];
  categorias: any[] = [];
  categoriaSeleccionada: string = '';
  precioMaximo: number = 5000;
  cargando: boolean = true;

  skeletons = Array(8).fill(0);

  ngOnInit(): void {
    this.cargarCategorias();
    this.cargarProductos();

    this.sub = this.productoCompartidoService.productoSeleccionado$.subscribe((producto: any) => {
      this.productos = [producto];
      this.cargando = false;
      this.cdr.markForCheck();
    });
  }

  ngOnDestroy(): void {
    if (this.sub) this.sub.unsubscribe();
  }

  cargarCategorias(): void {
    this.http.get<any[]>('http://localhost:8080/api/categorias').subscribe({
      next: (res) => {
        this.categorias = res;
        this.cdr.markForCheck();
      },
    });
  }

  cargarProductos(): void {
    this.cargando = true;
    this.cdr.markForCheck();

    let url = `http://localhost:8080/api/productos/filtrar?`;
    if (this.categoriaSeleccionada) url += `categoria=${this.categoriaSeleccionada}&`;
    if (this.precioMaximo) url += `precioMax=${this.precioMaximo}`;

    this.http.get<any[]>(url).subscribe({
      next: (res) => {
        this.productos = res;
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: () => {
        this.cargando = false;
        this.cdr.markForCheck();
      },
    });
  }

  aplicarFiltros(): void {
    this.cargarProductos();
  }

  limpiarFiltros(): void {
    this.categoriaSeleccionada = '';
    this.precioMaximo = 5000;
    this.cargarProductos();
  }
}
