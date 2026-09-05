import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { Navbar } from '../../components/navbar/navbar';
import { NotificacionService } from '../../services/notificacion/notificacion.service';

@Component({
  selector: 'app-panel-control',
  standalone: true,
  imports: [CommonModule, RouterLink, RouterLinkActive, RouterOutlet, Navbar],
  templateUrl: './panel-control.html',
  styleUrls: ['./panel-control.css']
})
export class PanelControlComponent implements OnInit {
  public notificacionService = inject(NotificacionService);

  ngOnInit(): void {
    // Asegura que el contador esté fresco al entrar al panel
    this.notificacionService.actualizarPendientes();
  }
}
