package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.domain.models.Producto;
import java.util.List;

public interface ObtenerProductosInicioUseCase {
    List<Producto> ejecutar();
}