package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DetallePedidoJpaRepository extends JpaRepository<DetallePedidoEntity, Integer> {
    List<DetallePedidoEntity> findByPedidoIdPedido(Integer idPedido);
}
