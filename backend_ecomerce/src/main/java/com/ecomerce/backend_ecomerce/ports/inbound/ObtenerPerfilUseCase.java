package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.PerfilUsuarioDto;

public interface ObtenerPerfilUseCase {
    PerfilUsuarioDto ejecutar(Integer idUsuario);
}