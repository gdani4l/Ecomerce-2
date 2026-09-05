import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { Navbar } from '../../components/navbar/navbar';

@Component({
  selector: 'app-panel-vendedor',
  standalone: true,
  imports: [CommonModule, RouterLink, RouterLinkActive, RouterOutlet, Navbar],
  templateUrl: './panel-vendedor.html',
  styleUrls: ['./panel-vendedor.css'],
})
export class PanelVendedorComponent {}
