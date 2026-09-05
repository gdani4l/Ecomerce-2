package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.CompraDto;
import com.ecomerce.backend_ecomerce.ports.outbound.MisComprasPort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class MisComprasPersistenceAdapter implements MisComprasPort {

    private final CompradorJpaRepository compradorJpaRepository;
    private final PedidoJpaRepository pedidoJpaRepository;
    private final DetallePedidoJpaRepository detallePedidoJpaRepository;
    private final ProductoJpaRepository productoJpaRepository;
    private final PagoJpaRepository pagoJpaRepository;

    public MisComprasPersistenceAdapter(CompradorJpaRepository compradorJpaRepository,
                                        PedidoJpaRepository pedidoJpaRepository,
                                        DetallePedidoJpaRepository detallePedidoJpaRepository,
                                        ProductoJpaRepository productoJpaRepository,
                                        PagoJpaRepository pagoJpaRepository) {
        this.compradorJpaRepository = compradorJpaRepository;
        this.pedidoJpaRepository = pedidoJpaRepository;
        this.detallePedidoJpaRepository = detallePedidoJpaRepository;
        this.productoJpaRepository = productoJpaRepository;
        this.pagoJpaRepository = pagoJpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<CompraDto> obtenerComprasPorUsuario(Integer idUsuario) {
        CompradorEntity comprador = compradorJpaRepository.findByIdUsuario(idUsuario)
                .orElseThrow(() -> new RuntimeException("No se encontró el perfil de comprador"));

        Map<Integer, String> nombreProducto = new HashMap<>();
        Map<Integer, String> imagenProducto = new HashMap<>();
        for (ProductoEntity p : productoJpaRepository.findAll()) {
            nombreProducto.put(p.getIdProducto(), p.getNombre());
            if (p.getImagenes() != null && !p.getImagenes().isEmpty()) {
                imagenProducto.put(p.getIdProducto(), p.getImagenes().get(0).getUrlImagen());
            }
        }

        Map<Integer, String> metodoPorPedido = new HashMap<>();
        for (PagoEntity pago : pagoJpaRepository.findAll()) {
            if (pago.getPedido() != null) {
                metodoPorPedido.put(pago.getPedido().getIdPedido(), pago.getMetodoPago());
            }
        }

        List<CompraDto> compras = new ArrayList<>();
        List<PedidoEntity> pedidos = pedidoJpaRepository
                .findByIdCompradorOrderByFechaPedidoDesc(comprador.getIdComprador());

        for (PedidoEntity pedido : pedidos) {
            List<CompraDto.ItemCompraDto> items = new ArrayList<>();
            for (DetallePedidoEntity det : detallePedidoJpaRepository.findByPedidoIdPedido(pedido.getIdPedido())) {
                items.add(new CompraDto.ItemCompraDto(
                        det.getIdProducto(),
                        nombreProducto.getOrDefault(det.getIdProducto(), "Producto #" + det.getIdProducto()),
                        imagenProducto.get(det.getIdProducto()),
                        det.getCantidad(),
                        det.getPrecioUnitario(),
                        det.getSubtotal()));
            }

            compras.add(new CompraDto(
                    pedido.getIdPedido(),
                    pedido.getFechaPedido(),
                    pedido.getSubtotal(),
                    pedido.getIgv(),
                    pedido.getTotal(),
                    pedido.getEstado(),
                    metodoPorPedido.getOrDefault(pedido.getIdPedido(), "—"),
                    items));
        }
        return compras;
    }
}
