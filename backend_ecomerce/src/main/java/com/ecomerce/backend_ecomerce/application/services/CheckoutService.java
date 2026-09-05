package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.DetalleCarrito;
import com.ecomerce.backend_ecomerce.domain.models.DetallePedido;
import com.ecomerce.backend_ecomerce.domain.models.Pedido;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.CheckoutResponseDto;
import com.ecomerce.backend_ecomerce.ports.inbound.ProcesarCheckoutUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.CarritoRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.PedidoRepositoryPort;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

public class CheckoutService implements ProcesarCheckoutUseCase {

    private final PedidoRepositoryPort pedidoRepositoryPort;
    private final CarritoRepositoryPort carritoRepositoryPort;

    public CheckoutService(PedidoRepositoryPort pedidoRepositoryPort,
                           CarritoRepositoryPort carritoRepositoryPort) {
        this.pedidoRepositoryPort = pedidoRepositoryPort;
        this.carritoRepositoryPort = carritoRepositoryPort;
    }

    @Override
    public CheckoutResponseDto iniciarCheckout(Integer idUsuario) {
        Integer idCompradorReal = carritoRepositoryPort.obtenerIdCompradorPorIdUsuario(idUsuario);
        if (idCompradorReal == null) {
            throw new RuntimeException("Perfil de comprador no encontrado.");
        }

        var carritoOpt = carritoRepositoryPort.findActivoByUsuarioId(idUsuario);
        if (carritoOpt.isEmpty()) {
            throw new RuntimeException("Carrito no encontrado.");
        }

        List<DetalleCarrito> itemsCarrito = carritoRepositoryPort.findDetallesByCarritoId(carritoOpt.get().getIdCarrito());

        if (itemsCarrito == null || itemsCarrito.isEmpty()) {
            throw new RuntimeException("El carrito está vacío.");
        }

        BigDecimal subtotal = itemsCarrito.stream()
                .map(DetalleCarrito::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (subtotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("El carrito está vacío.");
        }

        BigDecimal igv = subtotal.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(igv).setScale(2, RoundingMode.HALF_UP);

        Pedido pedidoPendiente = new Pedido();
        pedidoPendiente.setIdComprador(idCompradorReal);
        pedidoPendiente.setFechaPedido(LocalDateTime.now());
        pedidoPendiente.setSubtotal(subtotal);
        pedidoPendiente.setIgv(igv);
        pedidoPendiente.setTotal(total);
        pedidoPendiente.setEstado("PENDIENTE_PAGO");

        List<DetallePedido> detallesPedido = itemsCarrito.stream().map(item ->
                new DetallePedido(
                        item.getProducto().getIdProducto(),
                        item.getCantidad(),
                        item.getProducto().getPrecio(),
                        item.getSubtotal()
                )
        ).collect(Collectors.toList());
        pedidoPendiente.setDetalles(detallesPedido);

        Pedido pedidoGuardado = pedidoRepositoryPort.guardarPedido(pedidoPendiente);

        return new CheckoutResponseDto(
                "SIMULACION",
                "DEMO",
                pedidoGuardado.getIdPedido(),
                subtotal,
                igv,
                total
        );
    }
}
