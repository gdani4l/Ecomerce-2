import { CanActivateFn, Router } from '@angular/router';
import { inject, PLATFORM_ID } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { catchError, map, of } from 'rxjs';

export const sesionGuard: CanActivateFn = (route) => {
  const platformId = inject(PLATFORM_ID);
  const router = inject(Router);
  const http = inject(HttpClient);

  if (!isPlatformBrowser(platformId)) {
    return true;
  }

  const sesion = localStorage.getItem('usuario_sesion');
  const token = localStorage.getItem('token');
  if (!sesion || !token) {
    localStorage.removeItem('usuario_sesion');
    localStorage.removeItem('token');
    return router.parseUrl('/login');
  }

  let usuario: any;
  try {
    usuario = JSON.parse(sesion);
  } catch {
    localStorage.removeItem('usuario_sesion');
    localStorage.removeItem('token');
    return router.parseUrl('/login');
  }

  const rolRequerido = route.data?.['rol'] as string | undefined;
  if (rolRequerido) {
    const roles: string[] = Array.isArray(usuario.roles)
      ? usuario.roles.map((r: string) => r.toUpperCase())
      : [];
    if (!roles.includes(rolRequerido)) {
      return router.parseUrl('/inicio');
    }
  }

  return http.get<any>(`http://localhost:8080/api/auth/estado/${usuario.idUsuario}`).pipe(
    map((res) => {
      if (res?.activo) {
        return true;
      }
      localStorage.removeItem('usuario_sesion');
      localStorage.removeItem('token');
      return router.parseUrl('/login');
    }),
    catchError(() => of(router.parseUrl('/login')))
  );
};
