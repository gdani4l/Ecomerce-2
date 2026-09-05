package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface VendedorJpaRepository extends JpaRepository<VendedorEntity, Integer> {
    Optional<VendedorEntity> findByIdUsuario(Integer idUsuario);
}