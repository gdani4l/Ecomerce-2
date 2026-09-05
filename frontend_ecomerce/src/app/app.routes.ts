import { Routes } from '@angular/router';
import { Login } from './pages/login/login';
import { Registro } from './pages/registro/registro';
import { Inicio } from './pages/inicio/inicio';
import { RegistroVendedorComponent } from './pages/registro-vendedor/registro-vendedor';
import { PerfilComponent } from './pages/perfil/perfil';
import { ProductoComponent } from './pages/producto/producto';
import { CheckoutComponent } from './pages/checkout/checkout';
import { MisComprasComponent } from './pages/mis-compras/mis-compras';
import { AdminVentasRealizadasComponent } from './pages/admin-ventas-realizadas/admin-ventas-realizadas';
import { ComprobantesVendedorComponent } from './pages/panel-vendedor/comprobantes/comprobantes';
import { RecuperarPasswordComponent } from './pages/recuperar-password/recuperar-password';
import { ResetearPasswordComponent } from './pages/resetear-password/resetear-password';
import { PanelControlComponent } from './pages/panel-control/panel-control';
import { ModeracionSolicitudesComponent } from './pages/moderacion-solicitudes/moderacion-solicitudes';
import { CategoriasComponent } from './pages/categorias/categorias';
import { AdminDashboardVentasComponent } from './pages/admin-dashboard-ventas/admin-dashboard-ventas';
import { AdminDashboardGananciasComponent } from './pages/admin-dashboard-ganancias/admin-dashboard-ganancias';
import { AdminDashboardRankingsComponent } from './pages/admin-dashboard-rankings/admin-dashboard-rankings';
import { AdminUsuariosComponent } from './pages/admin-usuarios/admin-usuarios';
import { AdminProductosComponent } from './pages/admin-productos/admin-productos';
import { PanelVendedorComponent } from './pages/panel-vendedor/panel-vendedor';
import { NuevaSolicitudComponent } from './pages/panel-vendedor/nueva-solicitud/nueva-solicitud';
import { MisSolicitudesComponent } from './pages/panel-vendedor/mis-solicitudes/mis-solicitudes';
import { ResumenVentasComponent } from './pages/panel-vendedor/resumen-ventas/resumen-ventas';
import { HistorialVentasComponent } from './pages/panel-vendedor/historial-ventas/historial-ventas';
import { ProductosTopComponent } from './pages/panel-vendedor/productos-top/productos-top';
import { GananciasVendedorComponent } from './pages/panel-vendedor/ganancias/ganancias';
import { sesionGuard } from './guards/sesion.guard';

export const routes: Routes = [
  { path: 'login', component: Login },
  { path: 'registro', component: Registro },
  { path: 'recuperar-password', component: RecuperarPasswordComponent },
  { path: 'resetear-password', component: ResetearPasswordComponent },
  { path: 'inicio', component: Inicio },
  { path: 'registro-vendedor', component: RegistroVendedorComponent, canActivate: [sesionGuard] },
  { path: 'perfil', component: PerfilComponent, canActivate: [sesionGuard] },
  { path: 'checkout', component: CheckoutComponent, canActivate: [sesionGuard] },
  { path: 'producto/:id', component: ProductoComponent },
  { path: 'mis-compras', component: MisComprasComponent, canActivate: [sesionGuard] },
  {
    path: 'panel-control',
    component: PanelControlComponent,
    canActivate: [sesionGuard],
    data: { rol: 'ADMIN' },
    children: [
      { path: '', redirectTo: 'dashboard-ventas', pathMatch: 'full' },
      { path: 'dashboard-ventas', component: AdminDashboardVentasComponent },
      { path: 'dashboard-ganancias', component: AdminDashboardGananciasComponent },
      { path: 'dashboard-rankings', component: AdminDashboardRankingsComponent },
      { path: 'moderacion', component: ModeracionSolicitudesComponent },
      { path: 'ventas-realizadas', component: AdminVentasRealizadasComponent },
      { path: 'categorias', component: CategoriasComponent },
      { path: 'usuarios', component: AdminUsuariosComponent },
      { path: 'productos', component: AdminProductosComponent },
    ],
  },
  {
    path: 'panel-vendedor',
    component: PanelVendedorComponent,
    canActivate: [sesionGuard],
    data: { rol: 'VENDEDOR' },
    children: [
      { path: '', redirectTo: 'nueva-solicitud', pathMatch: 'full' },
      { path: 'nueva-solicitud', component: NuevaSolicitudComponent },
      { path: 'mis-solicitudes', component: MisSolicitudesComponent },
      { path: 'resumen-ventas', component: ResumenVentasComponent },
      { path: 'comprobantes', component: ComprobantesVendedorComponent },
      { path: 'historial-ventas', component: HistorialVentasComponent },
      { path: 'productos-top', component: ProductosTopComponent },
      { path: 'ganancias', component: GananciasVendedorComponent },
    ],
  },
  { path: '', redirectTo: 'inicio', pathMatch: 'full' },
];