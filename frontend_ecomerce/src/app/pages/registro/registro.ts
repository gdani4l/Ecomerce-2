import { Component, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth/service';
import { AlertService } from '../../services/alert/service';

@Component({
  selector: 'app-registro',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './registro.html',
  styleUrls: ['./registro.css'],
})
export class Registro {
  private authService = inject(AuthService);
  private alertService = inject(AlertService);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  usuario = {
    primerNombre: '',
    segundoNombre: '',
    apellidoPaterno: '',
    apellidoMaterno: '',
    correo: '',
    contrasena: '',
    telefono: '',
  };

  confirmarContrasena: string = '';
  mostrarContrasena: boolean = false;

  onRegistro(): void {
    if (
      !this.usuario.primerNombre ||
      !this.usuario.apellidoPaterno ||
      !this.usuario.apellidoMaterno ||
      !this.usuario.telefono ||
      !this.usuario.correo ||
      !this.usuario.contrasena
    ) {
      this.alertService.mostrar('Por favor, complete los campos obligatorios (*).', 'alerta');
      return;
    }

    if (this.usuario.telefono && this.usuario.telefono.trim().length < 9) {
      this.alertService.mostrar('El número de teléfono debe tener al menos 9 dígitos.', 'alerta');
      return;
    }

    if (this.usuario.contrasena !== this.confirmarContrasena) {
      this.alertService.mostrar('Las contraseñas no coinciden.', 'error');
      return;
    }

    this.authService.registrarComprador(this.usuario).subscribe({
      next: (compradorCreado) => {
        this.alertService.mostrar('¡Cuenta creada con éxito! Redirigiendo...', 'alerta');
        this.cdr.markForCheck();
        setTimeout(() => {
          this.router.navigate(['/login']);
          this.cdr.markForCheck();
        }, 2500);
      },
      error: (err) => {
        const msg = err.error?.error || 'Error al intentar registrar la cuenta.';
        this.alertService.mostrar(msg, 'error');
        this.cdr.markForCheck();
      },
    });
  }
}
