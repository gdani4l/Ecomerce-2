import { Component, inject, ChangeDetectorRef } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../services/auth/service';
import { AlertService } from '../../services/alert/service';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class Login {
  private authService = inject(AuthService);
  private alertService = inject(AlertService);
  private router = inject(Router);
  private cdr = inject(ChangeDetectorRef);

  correo: string = '';
  contrasena: string = '';
  mostrarContrasena: boolean = false;

  onLogin(): void {
    if (!this.correo || !this.contrasena) {
      this.alertService.mostrar('Por favor, rellene todos los campos.', 'alerta');
      return;
    }

    this.authService.login(this.correo, this.contrasena).subscribe({
      next: (respuesta) => {
        localStorage.setItem('token', respuesta.token);
        localStorage.setItem('usuario_sesion', JSON.stringify(respuesta.usuario));
        this.router.navigate(['/inicio']);
        this.cdr.markForCheck();
      },
      error: (err) => {
        const msg = err.error?.error || 'Ocurrió un error al iniciar sesión.';
        this.alertService.mostrar(msg, 'error');
        this.cdr.markForCheck();
      }
    });
  }
}