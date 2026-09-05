import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';

interface UsuarioAdmin {
  idUsuario: number;
  nombreCompleto: string;
  correo: string;
  estado: string;
  esVendedor: boolean;
}

@Component({
  selector: 'app-admin-usuarios',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-usuarios.html',
  styleUrls: ['./admin-usuarios.css']
})
export class AdminUsuariosComponent implements OnInit {
  private http = inject(HttpClient);
  private cdr = inject(ChangeDetectorRef);

  usuarios: UsuarioAdmin[] = [];
  cargando: boolean = true;
  filtro: string = '';
  mensaje: string = '';
  tipoMensaje: 'exito' | 'error' = 'exito';

  ngOnInit(): void {
    this.cargarUsuarios();
  }

  cargarUsuarios(): void {
    this.cargando = true;
    this.http.get<UsuarioAdmin[]>('http://localhost:8080/api/admin/usuarios').subscribe({
      next: (res) => {
        this.usuarios = res;
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: () => {
        this.cargando = false;
        this.mostrarMensaje('No se pudieron cargar los usuarios', 'error');
      }
    });
  }

  get usuariosFiltrados(): UsuarioAdmin[] {
    if (!this.filtro.trim()) return this.usuarios;
    const f = this.filtro.toLowerCase();
    return this.usuarios.filter(u =>
      u.nombreCompleto.toLowerCase().includes(f) ||
      u.correo.toLowerCase().includes(f)
    );
  }

  cambiarEstado(usuario: UsuarioAdmin): void {
    const nuevoEstado = usuario.estado === 'ACTIVO' ? 'INACTIVO' : 'ACTIVO';
    this.http.put(`http://localhost:8080/api/admin/usuarios/${usuario.idUsuario}/estado`, { estado: nuevoEstado })
      .subscribe({
        next: () => {
          usuario.estado = nuevoEstado;
          this.mostrarMensaje(
            `Usuario ${usuario.nombreCompleto} ahora está ${nuevoEstado}`,
            'exito'
          );
          this.cdr.markForCheck();
        },
        error: () => {
          this.mostrarMensaje('No se pudo cambiar el estado del usuario', 'error');
        }
      });
  }

  private mostrarMensaje(texto: string, tipo: 'exito' | 'error'): void {
    this.mensaje = texto;
    this.tipoMensaje = tipo;
    this.cdr.markForCheck();
    setTimeout(() => {
      this.mensaje = '';
      this.cdr.markForCheck();
    }, 3500);
  }
}
