package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoJpaRepository extends JpaRepository<PedidoEntity, Integer> {
    List<PedidoEntity> findByIdCompradorOrderByFechaPedidoDesc(Integer idComprador);

    List<PedidoEntity> findByEstado(String estado);
}
