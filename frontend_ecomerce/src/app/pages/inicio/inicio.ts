import { Component, inject, OnInit, ChangeDetectorRef, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Subject, Subscription, catchError, debounceTime, distinctUntilChanged, of, switchMap } from 'rxjs';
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
  private filtroSub!: Subscription;
  private productoSub!: Subscription;
  private filtroSubject = new Subject<string>();

  productos: any[] = [];
  categorias: any[] = [];
  categoriaSeleccionada: string = '';
  precioMaximo: number = 5000;
  cargando: boolean = true;

  skeletons = Array(8).fill(0);

  ngOnInit(): void {
    this.cargarCategorias();

    this.filtroSub = this.filtroSubject
      .pipe(
        debounceTime(250),
        distinctUntilChanged(),
        switchMap((url) => this.http.get<any[]>(url).pipe(catchError(() => of(null))))
      )
      .subscribe((res) => {
        if (res) {
          this.productos = res;
        }
        this.cargando = false;
        this.cdr.markForCheck();
      });

    this.aplicarFiltros();

    this.productoSub = this.productoCompartidoService.productoSeleccionado$.subscribe((producto: any) => {
      this.productos = [producto];
      this.cargando = false;
      this.cdr.markForCheck();
    });
  }

  ngOnDestroy(): void {
    if (this.filtroSub) this.filtroSub.unsubscribe();
    if (this.productoSub) this.productoSub.unsubscribe();
  }

  cargarCategorias(): void {
    this.http.get<any[]>('/api/categorias').subscribe({
      next: (res) => {
        this.categorias = res;
        this.cdr.markForCheck();
      },
    });
  }

  aplicarFiltros(): void {
    this.filtroSubject.next(this.construirUrlFiltros());
  }

  limpiarFiltros(): void {
    this.categoriaSeleccionada = '';
    this.precioMaximo = 5000;
    this.aplicarFiltros();
  }

  private construirUrlFiltros(): string {
    let url = `/api/productos/filtrar?`;
    if (this.categoriaSeleccionada) url += `categoria=${this.categoriaSeleccionada}&`;
    if (this.precioMaximo) url += `precioMax=${this.precioMaximo}`;
    return url;
  }
}
