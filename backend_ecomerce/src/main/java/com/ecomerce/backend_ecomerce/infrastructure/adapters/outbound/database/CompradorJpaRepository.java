package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CompradorJpaRepository extends JpaRepository<CompradorEntity, Integer> {
    Optional<CompradorEntity> findByIdUsuario(Integer idUsuario);
}