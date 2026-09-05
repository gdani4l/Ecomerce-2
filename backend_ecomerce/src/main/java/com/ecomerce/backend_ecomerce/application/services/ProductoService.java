package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.Producto;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerProductosInicioUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoRepositoryPort;
import java.util.List;

public class ProductoService implements ObtenerProductosInicioUseCase {

    private final ProductoRepositoryPort productoRepositoryPort;

    public ProductoService(ProductoRepositoryPort productoRepositoryPort) {
        this.productoRepositoryPort = productoRepositoryPort;
    }

    @Override
    public List<Producto> ejecutar() {
        return productoRepositoryPort.buscarDisponiblesParaInicio();
    }
}