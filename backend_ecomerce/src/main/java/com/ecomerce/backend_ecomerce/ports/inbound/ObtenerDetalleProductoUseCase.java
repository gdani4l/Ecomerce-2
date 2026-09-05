package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoDetalleDto;

public interface ObtenerDetalleProductoUseCase {
    ProductoDetalleDto ejecutar(Integer idProducto);
}