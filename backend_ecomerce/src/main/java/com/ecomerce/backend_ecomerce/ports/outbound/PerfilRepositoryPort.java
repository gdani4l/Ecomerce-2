package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.PerfilUsuarioDto;

public interface PerfilRepositoryPort {
    PerfilUsuarioDto obtenerResumenPerfil(Integer idUsuario);
    void actualizarDatosPerfil(PerfilUsuarioDto dto);
}