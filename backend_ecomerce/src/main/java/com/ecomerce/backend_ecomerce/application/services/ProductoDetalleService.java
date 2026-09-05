package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoDetalleDto;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerDetalleProductoUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoDetalleRepositoryPort;

public class ProductoDetalleService implements ObtenerDetalleProductoUseCase {

    private final ProductoDetalleRepositoryPort productoDetalleRepositoryPort;

    public ProductoDetalleService(ProductoDetalleRepositoryPort productoDetalleRepositoryPort) {
        this.productoDetalleRepositoryPort = productoDetalleRepositoryPort;
    }

    @Override
    public ProductoDetalleDto ejecutar(Integer idProducto) {
        return productoDetalleRepositoryPort.obtenerDetalle(idProducto);
    }
}