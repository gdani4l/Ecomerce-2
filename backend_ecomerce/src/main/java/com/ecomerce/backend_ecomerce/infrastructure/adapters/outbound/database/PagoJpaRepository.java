package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PagoJpaRepository extends JpaRepository<PagoEntity, Integer> {
    PagoEntity findByTokenTransaccion(String tokenTransaccion);
}