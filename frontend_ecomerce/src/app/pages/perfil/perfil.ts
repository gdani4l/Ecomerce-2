import { Component, inject, OnInit, ChangeDetectorRef, PLATFORM_ID } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { Router } from '@angular/router';
import { Navbar } from '../../components/navbar/navbar';
import { UbigeoService, Ubicacion } from '../../services/ubigeo/ubigeo.service';

@Component({
  selector: 'app-perfil',
  standalone: true,
  imports: [CommonModule, FormsModule, Navbar],
  templateUrl: './perfil.html',
  styleUrls: ['./perfil.css'],
})
export class PerfilComponent implements OnInit {
  private http = inject(HttpClient);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);
  private platformId = inject(PLATFORM_ID);
  private ubigeoService = inject(UbigeoService);

  perfil: any = null;
  cargando: boolean = true;
  errorMensaje: string = '';
  mensajeGuardado: boolean = false;

  departamentos: Ubicacion[] = [];
  provincias: Ubicacion[] = [];
  distritos: Ubicacion[] = [];

  ngOnInit(): void {
    this.departamentos = this.ubigeoService.getDepartamentos();
    this.cargarDatosPerfil();
  }

  cargarDatosPerfil(): void {
    if (isPlatformBrowser(this.platformId)) {
      const sesion = localStorage.getItem('usuario_sesion');
      if (!sesion) {
        this.router.navigate(['/login']);
        return;
      }

      const datosSesion = JSON.parse(sesion);
      const idUsuario = datosSesion.idUsuario;

      this.http.get<any>(`http://localhost:8080/api/perfil/usuario/${idUsuario}`).subscribe({
        next: (res) => {
          this.perfil = res;
          this.cargando = false;
          this.precargarUbicaciones();
          this.cdr.markForCheck();
        },
        error: () => {
          this.errorMensaje = 'No se pudo cargar la información de tu perfil.';
          this.cargando = false;
          this.cdr.markForCheck();
        },
      });
    }
  }

  private precargarUbicaciones(): void {
    if (!this.perfil) return;

    if (this.perfil.departamento) {
      const codDepto = this.ubigeoService.buscarCodigoDepartamento(this.perfil.departamento);
      if (codDepto) {
        this.provincias = this.ubigeoService.getProvincias(codDepto);

        if (this.perfil.provincia) {
          const codProv = this.ubigeoService.buscarCodigoProvincia(codDepto, this.perfil.provincia);
          if (codProv) {
            this.distritos = this.ubigeoService.getDistritos(codProv);
          }
        }
      }
    }
  }

  onDepartamentoChange(): void {
    const codigo = this.ubigeoService.buscarCodigoDepartamento(this.perfil.departamento);
    this.provincias = codigo ? this.ubigeoService.getProvincias(codigo) : [];
    this.distritos = [];
    this.perfil.provincia = '';
    this.perfil.distrito = '';
    this.cdr.markForCheck();
  }

  onProvinciaChange(): void {
    const codDepto = this.ubigeoService.buscarCodigoDepartamento(this.perfil.departamento);
    const codProv = this.ubigeoService.buscarCodigoProvincia(codDepto, this.perfil.provincia);
    this.distritos = codProv ? this.ubigeoService.getDistritos(codProv) : [];
    this.perfil.distrito = '';
    this.cdr.markForCheck();
  }

  guardarCambios(): void {
    this.http.put(`http://localhost:8080/api/perfil/actualizar`, this.perfil).subscribe({
      next: () => {
        this.mensajeGuardado = true;
        this.cargarDatosPerfil();
        setTimeout(() => {
          this.mensajeGuardado = false;
          this.cdr.markForCheck();
        }, 3000);
      },
    });
  }

  obtenerEstrellas(reputacion: number): number[] {
    const total = Math.round(reputacion || 5);
    return Array(total).fill(0);
  }
}
