package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.GananciasDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoAdminDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoTopDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.UsuarioAdminDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VentaVendedorDto;
import java.util.List;

public interface AdminReportePort {
    List<VentaVendedorDto> obtenerVentasPorVendedor();
    List<UsuarioAdminDto> listarUsuarios();
    void cambiarEstadoUsuario(Integer idUsuario, String estado);

    List<ProductoAdminDto> listarProductosConTienda();

    GananciasDto obtenerGanancias(String periodo);

    List<ProductoTopDto> obtenerProductosMasVendidos(int limite);

    long contarSolicitudesPendientes();
}
