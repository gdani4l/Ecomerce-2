package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.DetallePedido;
import com.ecomerce.backend_ecomerce.domain.models.Pago;
import com.ecomerce.backend_ecomerce.domain.models.Pedido;
import java.util.List;
import java.util.Optional;

public interface PedidoRepositoryPort {
    Pedido guardarPedido(Pedido pedido);

    Pago guardarPago(Pago pago);

    void actualizarEstadoPagoYPedido(String tokenTransaccion, String estadoPago, String estadoPedido);

    Optional<Pedido> obtenerPedidoPorId(Integer idPedido);

    List<DetallePedido> obtenerDetallesPorPedido(Integer idPedido);

    Integer obtenerIdUsuarioPorComprador(Integer idComprador);
}
