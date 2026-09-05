package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentoJpaRepository extends JpaRepository<DocumentoEntity, Integer> {
    boolean existsByNumeroDocumento(String numeroDocumento);
}