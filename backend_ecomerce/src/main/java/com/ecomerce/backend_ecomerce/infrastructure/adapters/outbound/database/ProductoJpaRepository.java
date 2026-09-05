package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductoJpaRepository extends JpaRepository<ProductoEntity, Integer> {

    List<ProductoEntity> findByEstado(String estado);

    @Query("SELECT DISTINCT p FROM ProductoEntity p LEFT JOIN FETCH p.imagenes WHERE p.estado = :estado")
    List<ProductoEntity> findByEstadoWithImagenes(@Param("estado") String estado);
}