package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.PerfilUsuarioDto;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerPerfilUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ModificarPerfilUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.PerfilRepositoryPort;

public class PerfilService implements ObtenerPerfilUseCase, ModificarPerfilUseCase {

    private final PerfilRepositoryPort perfilRepositoryPort;

    public PerfilService(PerfilRepositoryPort perfilRepositoryPort) {
        this.perfilRepositoryPort = perfilRepositoryPort;
    }

    @Override
    public PerfilUsuarioDto ejecutar(Integer idUsuario) {
        return perfilRepositoryPort.obtenerResumenPerfil(idUsuario);
    }

    @Override
    public void ejecutar(PerfilUsuarioDto dto) {
        perfilRepositoryPort.actualizarDatosPerfil(dto);
    }
}