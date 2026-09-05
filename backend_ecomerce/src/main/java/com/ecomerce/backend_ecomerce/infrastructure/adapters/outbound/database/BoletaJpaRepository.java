package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BoletaJpaRepository extends JpaRepository<BoletaEntity, Integer> {
    List<BoletaEntity> findByTipo(String tipo);
    List<BoletaEntity> findByIdVendedorAndTipo(Integer idVendedor, String tipo);
    List<BoletaEntity> findByIdPedido(Integer idPedido);
}
