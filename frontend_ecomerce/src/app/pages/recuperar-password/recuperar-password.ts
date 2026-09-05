import { Component, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth/service';

@Component({
  selector: 'app-recuperar-password',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './recuperar-password.html',
  styleUrls: ['./recuperar-password.css'],
})
export class RecuperarPasswordComponent {
  private authService = inject(AuthService);
  private cdr = inject(ChangeDetectorRef);

  correo: string = '';
  cargando: boolean = false;
  enviado: boolean = false;
  mensajeError: string = '';

  solicitar(): void {
    this.mensajeError = '';
    if (!this.correo.trim()) {
      this.mensajeError = 'Ingresa tu correo electrónico.';
      return;
    }

    this.cargando = true;
    this.cdr.markForCheck();

    this.authService.solicitarRecuperacion(this.correo.trim()).subscribe({
      next: () => {
        this.enviado = true;
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: (err) => {
        this.mensajeError = err.error?.error || 'No se pudo procesar la solicitud.';
        this.cargando = false;
        this.cdr.markForCheck();
      },
    });
  }
}
