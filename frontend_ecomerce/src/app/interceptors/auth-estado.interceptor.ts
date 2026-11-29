import { HttpInterceptorFn } from '@angular/common/http';
import { inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { Router } from '@angular/router';
import { catchError, throwError } from 'rxjs';
import { AlertService } from '../services/alert/service';

export const authEstadoInterceptor: HttpInterceptorFn = (req, next) => {
  const platformId = inject(PLATFORM_ID);
  const router = inject(Router);
  const alertService = inject(AlertService);

  let peticion = req;

  if (isPlatformBrowser(platformId)) {
    const token = localStorage.getItem('token');
    if (token) {
      peticion = req.clone({
        setHeaders: { Authorization: `Bearer ${token}` }
      });
    }
  }

  return next(peticion).pipe(
    catchError((error) => {
      if (isPlatformBrowser(platformId)) {
        const codigo = error?.error?.codigo;

        const esErrorDeSesion =
          error?.status === 401 &&
          ['NO_AUTENTICADO', 'TOKEN_INVALIDO'].includes(codigo);

        if (esErrorDeSesion || (error?.status === 403 && codigo === 'USUARIO_INACTIVO')) {
          localStorage.removeItem('token');
          localStorage.removeItem('usuario_sesion');
          alertService.mostrar(
            error?.error?.error || 'Tu sesión ha finalizado. Inicia sesión nuevamente.',
            'error'
          );
          router.navigate(['/login']);
        } else if (error?.status === 403 && codigo === 'SIN_PERMISO') {
          alertService.mostrar(
            error?.error?.error || 'No tienes permisos para realizar esta acción.',
            'error'
          );
          router.navigate(['/inicio']);
        }
      }
      return throwError(() => error);
    })
  );
};
