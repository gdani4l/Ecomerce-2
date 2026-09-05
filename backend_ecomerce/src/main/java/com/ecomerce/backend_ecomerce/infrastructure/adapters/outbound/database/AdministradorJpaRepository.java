package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AdministradorJpaRepository extends JpaRepository<AdministradorEntity, Integer> {
    Optional<AdministradorEntity> findByIdUsuario(Integer idUsuario);
}