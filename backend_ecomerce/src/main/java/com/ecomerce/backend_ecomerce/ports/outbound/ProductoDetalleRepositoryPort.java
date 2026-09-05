package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoDetalleDto;

public interface ProductoDetalleRepositoryPort {
    ProductoDetalleDto obtenerDetalle(Integer idProducto);
}