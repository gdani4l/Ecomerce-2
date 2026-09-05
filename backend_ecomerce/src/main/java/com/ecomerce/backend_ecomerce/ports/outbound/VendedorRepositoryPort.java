package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.Vendedor;
import java.util.List;
import java.util.Optional;

public interface VendedorRepositoryPort {
    Vendedor guardar(Vendedor vendedor);

    Optional<Vendedor> buscarPorId(Integer id);

    Optional<Vendedor> buscarPorUsuarioId(Integer idUsuario);

    List<Vendedor> findAll();
}