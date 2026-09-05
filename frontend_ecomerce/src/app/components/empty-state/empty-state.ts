import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-empty-state',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './empty-state.html',
  styleUrls: ['./empty-state.css'],
})
export class EmptyStateComponent {
  @Input() icono: string = 'bi-inbox';
  @Input() titulo: string = 'No hay nada por aquí';
  @Input() mensaje: string = '';
  @Input() textoBoton: string = '';
  @Input() iconoBoton: string = 'bi-arrow-right';
  @Output() accion = new EventEmitter<void>();

  ejecutar(): void {
    this.accion.emit();
  }
}
