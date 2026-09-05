package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.GananciaPeriodoDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.ProductoVendedorTopDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.ResumenVendedorDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.VentaHistorialDto;

import java.time.LocalDate;
import java.util.List;

public interface VendedorReportePort {
    ResumenVendedorDto obtenerResumen(Integer idVendedor, LocalDate desde, LocalDate hasta);
    List<VentaHistorialDto> obtenerHistorialVentas(Integer idVendedor);
    List<ProductoVendedorTopDto> obtenerProductosTop(Integer idVendedor, int limite, LocalDate desde, LocalDate hasta);
    GananciaPeriodoDto obtenerGanancias(Integer idVendedor, String periodo);
}
