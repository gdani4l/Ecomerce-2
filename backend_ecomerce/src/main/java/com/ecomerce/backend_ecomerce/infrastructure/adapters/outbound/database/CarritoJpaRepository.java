package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface CarritoJpaRepository extends JpaRepository<CarritoEntity, Integer> {
    
    @Query("SELECT c FROM CarritoEntity c WHERE c.idComprador = (SELECT comp.idComprador FROM CompradorEntity comp WHERE comp.idUsuario = :idUsuario) AND c.estado = :estado")
    Optional<CarritoEntity> findCarritoActivoPorIdUsuario(@Param("idUsuario") Integer idUsuario, @Param("estado") String estado);
}