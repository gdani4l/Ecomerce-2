import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private http = inject(HttpClient);
  private apiUrl = 'http://localhost:8080/api/auth';
  private recuperacionUrl = 'http://localhost:8080/api/recuperacion';

  login(correo: string, contrasena: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/login`, { correo, contrasena });
  }

  registrarComprador(usuario: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/registro-comprador`, usuario);
  }

  solicitarRecuperacion(correo: string): Observable<any> {
    return this.http.post(`${this.recuperacionUrl}/solicitar`, { correo });
  }

  validarToken(token: string): Observable<any> {
    return this.http.get(`${this.recuperacionUrl}/validar?token=${token}`);
  }

  resetearPassword(token: string, nuevaPassword: string): Observable<any> {
    return this.http.post(`${this.recuperacionUrl}/resetear`, { token, nuevaPassword });
  }
}
