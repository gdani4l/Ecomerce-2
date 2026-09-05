package com.ecomerce.backend_ecomerce.ports.outbound;

import java.util.Optional;

public interface AdministradorRepositoryPort {
    Optional<Integer> buscarPorUsuarioId(Integer idUsuario);
}