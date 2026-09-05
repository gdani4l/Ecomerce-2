package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.application.services.boleta.BoletaService;
import com.ecomerce.backend_ecomerce.domain.models.DetallePedido;
import com.ecomerce.backend_ecomerce.domain.models.Pago;
import com.ecomerce.backend_ecomerce.domain.models.Pedido;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ConfirmarPagoRequestDto;
import com.ecomerce.backend_ecomerce.ports.inbound.ConfirmarPagoUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.GestionarCarritoUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.PedidoRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoRepositoryPort;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class ConfirmarPagoService implements ConfirmarPagoUseCase {

    private final PedidoRepositoryPort pedidoRepositoryPort;
    private final ProductoRepositoryPort productoRepositoryPort;
    private final GestionarCarritoUseCase gestionarCarritoUseCase;
    private final BoletaService boletaService;

    public ConfirmarPagoService(PedidoRepositoryPort pedidoRepositoryPort,
                                ProductoRepositoryPort productoRepositoryPort,
                                GestionarCarritoUseCase gestionarCarritoUseCase,
                                BoletaService boletaService) {
        this.pedidoRepositoryPort = pedidoRepositoryPort;
        this.productoRepositoryPort = productoRepositoryPort;
        this.gestionarCarritoUseCase = gestionarCarritoUseCase;
        this.boletaService = boletaService;
    }

    @Override
    public boolean confirmar(ConfirmarPagoRequestDto request) {
        Pedido pedido = pedidoRepositoryPort.obtenerPedidoPorId(request.getIdPedido())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        if ("PAGADO".equalsIgnoreCase(pedido.getEstado())) {
            throw new IllegalArgumentException("Este pedido ya fue pagado.");
        }

        String numeroTarjeta = request.getTransactionToken();
        boolean esExitoso = numeroTarjeta != null && !numeroTarjeta.endsWith("0002");

        String tokenTransaccion = "SIM-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Pago pago = new Pago();
        pago.setIdPedido(pedido.getIdPedido());
        pago.setFechaPago(LocalDateTime.now());
        pago.setMetodoPago(request.getMetodoPago() != null ? request.getMetodoPago() : "TARJETA");
        pago.setMonto(pedido.getTotal());
        pago.setTokenTransaccion(tokenTransaccion);
        pago.setEstado(esExitoso ? "APROBADO" : "RECHAZADO");

        pedidoRepositoryPort.guardarPago(pago);

        if (esExitoso) {
            pedidoRepositoryPort.actualizarEstadoPagoYPedido(tokenTransaccion, "APROBADO", "PAGADO");

            List<DetallePedido> detalles = pedidoRepositoryPort.obtenerDetallesPorPedido(pedido.getIdPedido());
            for (DetallePedido detalle : detalles) {
                productoRepositoryPort.descontarStock(detalle.getIdProducto(), detalle.getCantidad());
            }

            Integer idUsuario = pedidoRepositoryPort.obtenerIdUsuarioPorComprador(pedido.getIdComprador());
            if (idUsuario != null) {
                gestionarCarritoUseCase.limpiarCarrito(idUsuario);
            }

            try {
                boletaService.emitirBoletas(pedido.getIdPedido());
            } catch (Exception e) {
                System.err.println("No se pudieron emitir las boletas del pedido "
                        + pedido.getIdPedido() + ": " + e.getMessage());
            }
        } else {
            pedidoRepositoryPort.actualizarEstadoPagoYPedido(tokenTransaccion, "RECHAZADO", "FALLIDO");
        }

        return esExitoso;
    }
}
