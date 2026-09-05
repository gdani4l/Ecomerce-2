package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DetalleCarritoJpaRepository extends JpaRepository<DetalleCarritoEntity, Integer> {
    List<DetalleCarritoEntity> findByIdCarrito(Integer idCarrito);

    Optional<DetalleCarritoEntity> findByIdCarritoAndProductoIdProducto(Integer idCarrito, Integer idProducto);

    void deleteByIdCarrito(Integer idCarrito);
}