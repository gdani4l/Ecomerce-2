package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TokenRecuperacionJpaRepository extends JpaRepository<TokenRecuperacionEntity, Integer> {
    Optional<TokenRecuperacionEntity> findByToken(String token);
}
