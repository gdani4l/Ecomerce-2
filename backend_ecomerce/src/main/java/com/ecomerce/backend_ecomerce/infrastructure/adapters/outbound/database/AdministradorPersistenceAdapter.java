package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.ports.outbound.AdministradorRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class AdministradorPersistenceAdapter implements AdministradorRepositoryPort {

    private final AdministradorJpaRepository administradorJpaRepository;

    public AdministradorPersistenceAdapter(AdministradorJpaRepository administradorJpaRepository) {
        this.administradorJpaRepository = administradorJpaRepository;
    }

    @Override
    public Optional<Integer> buscarPorUsuarioId(Integer idUsuario) {
        return administradorJpaRepository.findByIdUsuario(idUsuario)
                .map(AdministradorEntity::getIdUsuario);
    }
}