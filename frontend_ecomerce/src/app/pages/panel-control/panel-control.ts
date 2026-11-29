import { Component, inject } from '@angular/core';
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
export class PanelControlComponent {
  public notificacionService = inject(NotificacionService);
}
