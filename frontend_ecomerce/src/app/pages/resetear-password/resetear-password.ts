import { Component, inject, OnInit, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth/service';

@Component({
  selector: 'app-resetear-password',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './resetear-password.html',
  styleUrls: ['./resetear-password.css'],
})
export class ResetearPasswordComponent implements OnInit {
  private route = inject(ActivatedRoute);
  private router = inject(Router);
  private authService = inject(AuthService);
  private cdr = inject(ChangeDetectorRef);

  token: string = '';
  nuevaPassword: string = '';
  confirmarPassword: string = '';
  mostrarPassword: boolean = false;

  validando: boolean = true;
  tokenValido: boolean = false;
  cargando: boolean = false;
  exito: boolean = false;
  mensajeError: string = '';

  ngOnInit(): void {
    this.token = this.route.snapshot.queryParamMap.get('token') || '';
    if (!this.token) {
      this.validando = false;
      this.tokenValido = false;
      this.mensajeError = 'El enlace no es válido.';
      return;
    }

    this.authService.validarToken(this.token).subscribe({
      next: () => {
        this.tokenValido = true;
        this.validando = false;
        this.cdr.markForCheck();
      },
      error: (err) => {
        this.tokenValido = false;
        this.validando = false;
        this.mensajeError = err.error?.error || 'El enlace no es válido o ha caducado.';
        this.cdr.markForCheck();
      },
    });
  }

  resetear(): void {
    this.mensajeError = '';

    if (!this.nuevaPassword || this.nuevaPassword.length < 6) {
      this.mensajeError = 'La contraseña debe tener al menos 6 caracteres.';
      return;
    }

    if (this.nuevaPassword !== this.confirmarPassword) {
      this.mensajeError = 'Las contraseñas no coinciden.';
      return;
    }

    this.cargando = true;
    this.cdr.markForCheck();

    this.authService.resetearPassword(this.token, this.nuevaPassword).subscribe({
      next: () => {
        this.exito = true;
        this.cargando = false;
        this.cdr.markForCheck();
        setTimeout(() => this.router.navigate(['/login']), 2500);
      },
      error: (err) => {
        this.mensajeError = err.error?.error || 'No se pudo actualizar la contraseña.';
        this.cargando = false;
        this.cdr.markForCheck();
      },
    });
  }
}
