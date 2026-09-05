import { Component, OnInit, inject, OnDestroy, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, NavigationEnd, RouterModule } from '@angular/router';
import { filter } from 'rxjs/operators';
import { Subscription } from 'rxjs';
import { CategoriaService, Categoria } from '../../services/categoria/categoria.service';
import { AlertService } from '../../services/alert/service';

@Component({
  selector: 'app-categorias',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './categorias.html',
  styleUrls: ['./categorias.css']
})
export class CategoriasComponent implements OnInit, OnDestroy {
  private categoriaService = inject(CategoriaService);
  private alertService = inject(AlertService);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  categorias: Categoria[] = [];
  cargando: boolean = false;
  modoEdicion: boolean = false;
  categoriaEditando: Categoria | null = null;
  formCategoria: { nombre: string; descripcion: string } = {
    nombre: '',
    descripcion: ''
  };
  mostrarModal: boolean = false;
  private routerSubscription!: Subscription;

  ngOnInit(): void {
    this.cargarCategorias();

    this.routerSubscription = this.router.events
      .pipe(filter(event => event instanceof NavigationEnd))
      .subscribe(() => {
        if (this.router.url.includes('/panel-control/categorias')) {
          this.cargarCategorias();
          this.cdr.markForCheck();
        }
      });
  }

  ngOnDestroy(): void {
    if (this.routerSubscription) {
      this.routerSubscription.unsubscribe();
    }
  }

  cargarCategorias(): void {
    this.cargando = true;
    this.cdr.markForCheck();

    this.categoriaService.listarTodas().subscribe({
      next: (res) => {
        this.categorias = res;
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: () => {
        this.alertService.mostrar('Error al cargar las categorías', 'error');
        this.cargando = false;
        this.cdr.markForCheck();
      }
    });
  }

  abrirModalCrear(): void {
    this.modoEdicion = false;
    this.categoriaEditando = null;
    this.formCategoria = { nombre: '', descripcion: '' };
    this.mostrarModal = true;
  }

  abrirModalEditar(categoria: Categoria): void {
    this.modoEdicion = true;
    this.categoriaEditando = categoria;
    this.formCategoria = {
      nombre: categoria.nombre,
      descripcion: categoria.descripcion || ''
    };
    this.mostrarModal = true;
  }

  cerrarModal(): void {
    this.mostrarModal = false;
    this.categoriaEditando = null;
    this.formCategoria = { nombre: '', descripcion: '' };
  }

  guardarCategoria(): void {
    if (!this.formCategoria.nombre.trim()) {
      this.alertService.mostrar('El nombre de la categoría es obligatorio', 'alerta');
      return;
    }

    const data = {
      nombre: this.formCategoria.nombre.trim(),
      descripcion: this.formCategoria.descripcion?.trim() || ''
    };

    if (this.modoEdicion && this.categoriaEditando) {
      this.categoriaService.actualizar(this.categoriaEditando.idCategoria, data).subscribe({
        next: () => {
          this.alertService.mostrar('Categoría actualizada correctamente', 'exito');
          this.cerrarModal();
          this.cargarCategorias();
        },
        error: (err) => {
          const msg = err.error?.error || 'Error al actualizar la categoría';
          this.alertService.mostrar(msg, 'error');
        }
      });
    } else {
      this.categoriaService.crear(data).subscribe({
        next: () => {
          this.alertService.mostrar('Categoría creada correctamente', 'exito');
          this.cerrarModal();
          this.cargarCategorias();
        },
        error: (err) => {
          const msg = err.error?.error || 'Error al crear la categoría';
          this.alertService.mostrar(msg, 'error');
        }
      });
    }
  }

  eliminarCategoria(id: number, nombre: string): void {
    if (confirm(`¿Estás seguro de eliminar la categoría "${nombre}"?\nEsta acción no se puede deshacer.`)) {
      this.categoriaService.eliminar(id).subscribe({
        next: () => {
          this.alertService.mostrar(`Categoría "${nombre}" eliminada`, 'exito');
          this.cargarCategorias();
        },
        error: (err) => {
          const msg = err.error?.error || 'Error al eliminar la categoría';
          this.alertService.mostrar(msg, 'error');
        }
      });
    }
  }
}