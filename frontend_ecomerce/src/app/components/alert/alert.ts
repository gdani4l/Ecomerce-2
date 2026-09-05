import { Component, inject, ChangeDetectorRef, effect } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AlertService } from '../../services/alert/service';

@Component({
  selector: 'app-alert',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './alert.html',
  styleUrls: ['./alert.css'],
})
export class AlertComponent {
  private alertService = inject(AlertService);
  private cdr = inject(ChangeDetectorRef);

  get alertas() {
    return this.alertService.alertas();
  }

  constructor() {
    effect(() => {
      this.alertService.alertas();
      this.cdr.markForCheck();
    });
  }

  cerrar(id: number): void {
    this.alertService.iniciarSalida(id);
    this.cdr.markForCheck();
  }
}
