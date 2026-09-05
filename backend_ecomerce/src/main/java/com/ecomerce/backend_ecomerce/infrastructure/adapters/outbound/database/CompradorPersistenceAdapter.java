package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.Comprador;
import com.ecomerce.backend_ecomerce.ports.outbound.CompradorRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class CompradorPersistenceAdapter implements CompradorRepositoryPort {

    private final CompradorJpaRepository compradorJpaRepository;

    public CompradorPersistenceAdapter(CompradorJpaRepository compradorJpaRepository) {
        this.compradorJpaRepository = compradorJpaRepository;
    }

    @Override
    public Comprador guardar(Comprador comprador) {
        CompradorEntity entity = new CompradorEntity(comprador.getUsuario().getIdUsuario());
        CompradorEntity entityGuardada = compradorJpaRepository.save(entity);

        comprador.setIdComprador(entityGuardada.getIdComprador());
        return comprador;
    }
}