package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.DetallePedido;
import com.ecomerce.backend_ecomerce.domain.models.Pago;
import com.ecomerce.backend_ecomerce.domain.models.Pedido;
import com.ecomerce.backend_ecomerce.ports.outbound.PedidoRepositoryPort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class PedidoPersistenceAdapter implements PedidoRepositoryPort {

    private final PedidoJpaRepository pedidoJpaRepository;
    private final PagoJpaRepository pagoJpaRepository;
    private final DetallePedidoJpaRepository detallePedidoJpaRepository;
    private final CompradorJpaRepository compradorJpaRepository;

    public PedidoPersistenceAdapter(PedidoJpaRepository pedidoJpaRepository,
                                    PagoJpaRepository pagoJpaRepository,
                                    DetallePedidoJpaRepository detallePedidoJpaRepository,
                                    CompradorJpaRepository compradorJpaRepository) {
        this.pedidoJpaRepository = pedidoJpaRepository;
        this.pagoJpaRepository = pagoJpaRepository;
        this.detallePedidoJpaRepository = detallePedidoJpaRepository;
        this.compradorJpaRepository = compradorJpaRepository;
    }

    @Override
    @Transactional
    public Pedido guardarPedido(Pedido pedido) {
        PedidoEntity entity = new PedidoEntity();
        entity.setIdComprador(pedido.getIdComprador());
        entity.setFechaPedido(pedido.getFechaPedido());
        entity.setSubtotal(pedido.getSubtotal());
        entity.setIgv(pedido.getIgv());
        entity.setTotal(pedido.getTotal());
        entity.setEstado(pedido.getEstado());

        if (pedido.getDetalles() != null) {
            entity.setDetalles(pedido.getDetalles().stream().map(d -> {
                DetallePedidoEntity detEntity = new DetallePedidoEntity();
                detEntity.setPedido(entity);
                detEntity.setIdProducto(d.getIdProducto());
                detEntity.setCantidad(d.getCantidad());
                detEntity.setPrecioUnitario(d.getPrecioUnitario());
                detEntity.setSubtotal(d.getSubtotal());
                return detEntity;
            }).collect(Collectors.toList()));
        }

        PedidoEntity saved = pedidoJpaRepository.save(entity);
        pedido.setIdPedido(saved.getIdPedido());
        return pedido;
    }

    @Override
    @Transactional
    public Pago guardarPago(Pago pago) {
        PagoEntity entity = new PagoEntity();

        PedidoEntity pedidoRef = pedidoJpaRepository.findById(pago.getIdPedido())
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        entity.setPedido(pedidoRef);
        entity.setFechaPago(pago.getFechaPago());
        entity.setMetodoPago(pago.getMetodoPago());
        entity.setMonto(pago.getMonto());
        entity.setTokenTransaccion(pago.getTokenTransaccion());
        entity.setEstado(pago.getEstado());

        PagoEntity saved = pagoJpaRepository.save(entity);
        pago.setIdPago(saved.getIdPago());
        return pago;
    }

    @Override
    @Transactional
    public void actualizarEstadoPagoYPedido(String tokenTransaccion, String estadoPago, String estadoPedido) {
        PagoEntity pago = pagoJpaRepository.findByTokenTransaccion(tokenTransaccion);
        if (pago != null) {
            pago.setEstado(estadoPago);
            pago.getPedido().setEstado(estadoPedido);
            pagoJpaRepository.save(pago);
            pedidoJpaRepository.save(pago.getPedido());
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Pedido> obtenerPedidoPorId(Integer idPedido) {
        return pedidoJpaRepository.findById(idPedido).map(entity -> {
            Pedido pedido = new Pedido();
            pedido.setIdPedido(entity.getIdPedido());
            pedido.setIdComprador(entity.getIdComprador());
            pedido.setFechaPedido(entity.getFechaPedido());
            pedido.setSubtotal(entity.getSubtotal());
            pedido.setIgv(entity.getIgv());
            pedido.setTotal(entity.getTotal());
            pedido.setEstado(entity.getEstado());
            return pedido;
        });
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetallePedido> obtenerDetallesPorPedido(Integer idPedido) {
        return detallePedidoJpaRepository.findByPedidoIdPedido(idPedido).stream()
                .map(e -> {
                    DetallePedido d = new DetallePedido(
                            e.getIdProducto(),
                            e.getCantidad(),
                            e.getPrecioUnitario(),
                            e.getSubtotal());
                    d.setIdDetallePedido(e.getIdDetallePedido());
                    return d;
                })
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Integer obtenerIdUsuarioPorComprador(Integer idComprador) {
        return compradorJpaRepository.findById(idComprador)
                .map(CompradorEntity::getIdUsuario)
                .orElse(null);
    }
}
