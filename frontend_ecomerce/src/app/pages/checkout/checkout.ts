import { Component, OnInit, inject, PLATFORM_ID, ChangeDetectorRef } from '@angular/core';
import { CommonModule, isPlatformBrowser } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { AlertService } from '../../services/alert/service';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  selector: 'app-checkout',
  standalone: true,
  imports: [CommonModule, FormsModule, Navbar],
  templateUrl: './checkout.html',
  styleUrls: ['./checkout.css']
})
export class CheckoutComponent implements OnInit {
  private http = inject(HttpClient);
  private router = inject(Router);
  private alertService = inject(AlertService);
  private platformId = inject(PLATFORM_ID);
  private cdr = inject(ChangeDetectorRef);

  datosCheckout: any = null;
  cargando: boolean = true;
  pagoProcesando: boolean = false;
  metodoPago: 'TARJETA' | 'YAPE' = 'TARJETA';

  numeroTarjeta: string = '';
  nombreTarjeta: string = '';
  vencimiento: string = '';
  cvv: string = '';
  telefonoYape: string = '';
  codigoYape: string = '';

  ngOnInit(): void {
    if (isPlatformBrowser(this.platformId)) {
      this.iniciarProcesoDePago();
    }
  }

  iniciarProcesoDePago(): void {
    let idUsuario = null;
    const sesion = localStorage.getItem('usuario_sesion');
    if (sesion) {
      const datos = JSON.parse(sesion);
      idUsuario = datos.idUsuario;
    }

    if (!idUsuario) {
      this.cargando = false;
      this.alertService.mostrar('Inicia sesión para proceder con el pago', 'error');
      this.router.navigate(['/login']);
      return;
    }

    this.http.post<any>(`http://localhost:8080/api/checkout/iniciar/${idUsuario}`, {}).subscribe({
      next: (res) => {
        this.datosCheckout = res;
        this.cargando = false;
        this.cdr.markForCheck();
      },
      error: (err) => {
        this.cargando = false;
        this.alertService.mostrar('Tu carrito está vacío o hubo un error', 'error');
        this.router.navigate(['/inicio']);
      }
    });
  }

  seleccionarMetodo(metodo: 'TARJETA' | 'YAPE'): void {
    this.metodoPago = metodo;
    this.cdr.markForCheck();
  }

  formatearNumeroTarjeta(event: any): void {
    let valor = event.target.value.replace(/\D/g, '').substring(0, 16);
    this.numeroTarjeta = valor.replace(/(.{4})/g, '$1 ').trim();
  }

  formatearVencimiento(event: any): void {
    let valor = event.target.value.replace(/\D/g, '').substring(0, 4);
    if (valor.length >= 2) {
      valor = valor.substring(0, 2) + '/' + valor.substring(2);
    }
    this.vencimiento = valor;
  }

  procesarPago(): void {
    if (this.metodoPago === 'TARJETA') {
      const numero = this.numeroTarjeta.replace(/\s/g, '');
      if (numero.length < 16) {
        this.alertService.mostrar('Ingresa un número de tarjeta válido (16 dígitos)', 'error');
        return;
      }
      if (!this.nombreTarjeta.trim()) {
        this.alertService.mostrar('Ingresa el nombre del titular', 'error');
        return;
      }
      if (this.vencimiento.length < 5) {
        this.alertService.mostrar('Ingresa la fecha de vencimiento', 'error');
        return;
      }
      if (this.cvv.length < 3) {
        this.alertService.mostrar('Ingresa el CVV', 'error');
        return;
      }
      this.enviarPago(numero);
    } else {
      if (this.telefonoYape.length < 9) {
        this.alertService.mostrar('Ingresa un número de teléfono válido', 'error');
        return;
      }
      if (this.codigoYape.length < 6) {
        this.alertService.mostrar('Ingresa el código de aprobación de Yape', 'error');
        return;
      }
      this.enviarPago(this.telefonoYape);
    }
  }

  private enviarPago(token: string): void {
    this.pagoProcesando = true;
    this.cdr.markForCheck();

    const request = {
      transactionToken: token,
      idPedido: this.datosCheckout.idPedido,
      metodoPago: this.metodoPago
    };

    this.http.post('http://localhost:8080/api/pagos/confirmar', request, { responseType: 'text' }).subscribe({
      next: () => {
        this.alertService.mostrar('¡Pago exitoso! Hemos recibido tu orden.', 'exito');
        this.router.navigate(['/inicio']);
      },
      error: () => {
        this.pagoProcesando = false;
        this.cdr.markForCheck();
        this.alertService.mostrar('El pago fue rechazado. Intenta con otro número.', 'error');
      }
    });
  }
}
