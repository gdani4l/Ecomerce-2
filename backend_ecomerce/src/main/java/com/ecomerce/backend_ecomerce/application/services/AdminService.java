package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.GananciasDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoAdminDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoTopDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.UsuarioAdminDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VentaVendedorDto;
import com.ecomerce.backend_ecomerce.ports.outbound.AdminReportePort;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoRepositoryPort;

import java.util.List;

public class AdminService {

    private final AdminReportePort adminReportePort;
    private final ProductoRepositoryPort productoRepositoryPort;

    public AdminService(AdminReportePort adminReportePort,
                        ProductoRepositoryPort productoRepositoryPort) {
        this.adminReportePort = adminReportePort;
        this.productoRepositoryPort = productoRepositoryPort;
    }

    public List<VentaVendedorDto> obtenerVentasPorVendedor() {
        return adminReportePort.obtenerVentasPorVendedor();
    }

    public List<UsuarioAdminDto> listarUsuarios() {
        return adminReportePort.listarUsuarios();
    }

    public void cambiarEstadoUsuario(Integer idUsuario, String estado) {
        if (!"ACTIVO".equals(estado) && !"INACTIVO".equals(estado)) {
            throw new RuntimeException("Estado inválido. Debe ser ACTIVO o INACTIVO.");
        }
        adminReportePort.cambiarEstadoUsuario(idUsuario, estado);
    }

    public List<ProductoAdminDto> listarProductosConTienda() {
        return adminReportePort.listarProductosConTienda();
    }

    public void cambiarEstadoProducto(Integer idProducto, String estado) {
        if (!"DISPONIBLE".equals(estado) && !"NO_DISPONIBLE".equals(estado)) {
            throw new RuntimeException("Estado inválido. Debe ser DISPONIBLE o NO_DISPONIBLE.");
        }
        productoRepositoryPort.actualizarEstado(idProducto, estado);
    }

    public GananciasDto obtenerGanancias(String periodo) {
        return adminReportePort.obtenerGanancias(periodo);
    }

    public List<ProductoTopDto> obtenerProductosMasVendidos(int limite) {
        return adminReportePort.obtenerProductosMasVendidos(limite);
    }

    public long contarSolicitudesPendientes() {
        return adminReportePort.contarSolicitudesPendientes();
    }
}
