import { Injectable, signal } from '@angular/core';

export interface Alerta {
  id: number;
  mensaje: string;
  tipo: 'exito' | 'alerta' | 'error';
  duracion: number;
  saliendo: boolean;
}

@Injectable({
  providedIn: 'root',
})
export class AlertService {
  private contadorId = 0;
  alertas = signal<Alerta[]>([]);

  mostrar(mensaje: string, tipo: 'exito' | 'alerta' | 'error', duracion: number = 4000): void {
    const nuevaAlerta: Alerta = {
      id: this.contadorId++,
      mensaje,
      tipo,
      duracion,
      saliendo: false,
    };

    this.alertas.update((lista) => {
      const nuevaLista = [...lista, nuevaAlerta];
      if (nuevaLista.length > 4) {
        nuevaLista.shift();
      }
      return nuevaLista;
    });

    setTimeout(() => {
      this.iniciarSalida(nuevaAlerta.id);
    }, duracion);
  }

  iniciarSalida(id: number): void {
    this.alertas.update((lista) =>
      lista.map((a) => (a.id === id ? { ...a, saliendo: true } : a))
    );
    setTimeout(() => this.remover(id), 300);
  }

  remover(id: number): void {
    this.alertas.update((lista) => lista.filter((a) => a.id !== id));
  }
}
