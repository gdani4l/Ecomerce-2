package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.Comprador;

public interface CompradorRepositoryPort {
    Comprador guardar(Comprador comprador);
}