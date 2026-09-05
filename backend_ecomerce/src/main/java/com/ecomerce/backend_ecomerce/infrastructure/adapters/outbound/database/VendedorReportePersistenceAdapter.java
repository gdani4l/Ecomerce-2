package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.GananciaPeriodoDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.ProductoVendedorTopDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.ResumenVendedorDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.VentaHistorialDto;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorReportePort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.IsoFields;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class VendedorReportePersistenceAdapter implements VendedorReportePort {

    private final PedidoJpaRepository pedidoJpaRepository;
    private final DetallePedidoJpaRepository detallePedidoJpaRepository;
    private final ProductoJpaRepository productoJpaRepository;

    private static final BigDecimal FACTOR_VENDEDOR = new BigDecimal("0.90");
    private static final BigDecimal FACTOR_TIENDA = new BigDecimal("0.10");

    public VendedorReportePersistenceAdapter(PedidoJpaRepository pedidoJpaRepository,
                                             DetallePedidoJpaRepository detallePedidoJpaRepository,
                                             ProductoJpaRepository productoJpaRepository) {
        this.pedidoJpaRepository = pedidoJpaRepository;
        this.detallePedidoJpaRepository = detallePedidoJpaRepository;
        this.productoJpaRepository = productoJpaRepository;
    }

    private Set<Integer> productosDelVendedor(Integer idVendedor) {
        Set<Integer> ids = new HashSet<>();
        for (ProductoEntity p : productoJpaRepository.findAll()) {
            if (idVendedor.equals(p.getIdVendedor())) {
                ids.add(p.getIdProducto());
            }
        }
        return ids;
    }

    private boolean dentroDelRango(LocalDateTime fecha, LocalDate desde, LocalDate hasta) {
        if (fecha == null) return false;
        LocalDate f = fecha.toLocalDate();
        if (desde != null && f.isBefore(desde)) return false;
        if (hasta != null && f.isAfter(hasta)) return false;
        return true;
    }

    @Override
    @Transactional(readOnly = true)
    public ResumenVendedorDto obtenerResumen(Integer idVendedor, LocalDate desde, LocalDate hasta) {
        Set<Integer> misProductos = productosDelVendedor(idVendedor);

        BigDecimal total = BigDecimal.ZERO;
        long unidades = 0;
        Set<Integer> pedidosContados = new HashSet<>();

        for (PedidoEntity pedido : pedidoJpaRepository.findByEstado("PAGADO")) {
            if (!dentroDelRango(pedido.getFechaPedido(), desde, hasta)) continue;
            for (DetallePedidoEntity det : detallePedidoJpaRepository.findByPedidoIdPedido(pedido.getIdPedido())) {
                if (misProductos.contains(det.getIdProducto())) {
                    total = total.add(det.getSubtotal());
                    unidades += det.getCantidad();
                    pedidosContados.add(pedido.getIdPedido());
                }
            }
        }

        BigDecimal ganancia = total.multiply(FACTOR_VENDEDOR).setScale(2, RoundingMode.HALF_UP);
        BigDecimal comision = total.multiply(FACTOR_TIENDA).setScale(2, RoundingMode.HALF_UP);

        return new ResumenVendedorDto(
                total.setScale(2, RoundingMode.HALF_UP),
                ganancia, comision, unidades, pedidosContados.size());
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaHistorialDto> obtenerHistorialVentas(Integer idVendedor) {
        Set<Integer> misProductos = productosDelVendedor(idVendedor);
        List<VentaHistorialDto> historial = new ArrayList<>();

        List<PedidoEntity> pagados = new ArrayList<>(pedidoJpaRepository.findByEstado("PAGADO"));
        pagados.sort((a, b) -> {
            LocalDateTime fa = a.getFechaPedido() != null ? a.getFechaPedido() : LocalDateTime.MIN;
            LocalDateTime fb = b.getFechaPedido() != null ? b.getFechaPedido() : LocalDateTime.MIN;
            return fb.compareTo(fa);
        });

        for (PedidoEntity pedido : pagados) {
            long unidades = 0;
            BigDecimal monto = BigDecimal.ZERO;
            for (DetallePedidoEntity det : detallePedidoJpaRepository.findByPedidoIdPedido(pedido.getIdPedido())) {
                if (misProductos.contains(det.getIdProducto())) {
                    unidades += det.getCantidad();
                    monto = monto.add(det.getSubtotal());
                }
            }
            if (unidades > 0) {
                BigDecimal ganancia = monto.multiply(FACTOR_VENDEDOR).setScale(2, RoundingMode.HALF_UP);
                historial.add(new VentaHistorialDto(
                        pedido.getIdPedido(),
                        pedido.getFechaPedido(),
                        pedido.getEstado(),
                        unidades,
                        monto.setScale(2, RoundingMode.HALF_UP),
                        ganancia));
            }
        }
        return historial;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductoVendedorTopDto> obtenerProductosTop(Integer idVendedor, int limite, LocalDate desde, LocalDate hasta) {
        Set<Integer> misProductos = productosDelVendedor(idVendedor);

        Map<Integer, Long> unidades = new HashMap<>();
        Map<Integer, BigDecimal> ingreso = new HashMap<>();

        for (PedidoEntity pedido : pedidoJpaRepository.findByEstado("PAGADO")) {
            if (!dentroDelRango(pedido.getFechaPedido(), desde, hasta)) continue;
            for (DetallePedidoEntity det : detallePedidoJpaRepository.findByPedidoIdPedido(pedido.getIdPedido())) {
                if (misProductos.contains(det.getIdProducto())) {
                    unidades.merge(det.getIdProducto(), (long) det.getCantidad(), Long::sum);
                    ingreso.merge(det.getIdProducto(), det.getSubtotal(), BigDecimal::add);
                }
            }
        }

        Map<Integer, String> nombreProducto = new HashMap<>();
        for (ProductoEntity p : productoJpaRepository.findAll()) {
            nombreProducto.put(p.getIdProducto(), p.getNombre());
        }

        List<ProductoVendedorTopDto> lista = new ArrayList<>();
        for (Map.Entry<Integer, Long> e : unidades.entrySet()) {
            lista.add(new ProductoVendedorTopDto(
                    e.getKey(),
                    nombreProducto.getOrDefault(e.getKey(), "Producto #" + e.getKey()),
                    e.getValue(),
                    ingreso.getOrDefault(e.getKey(), BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP)));
        }
        lista.sort((a, b) -> Long.compare(b.getUnidadesVendidas(), a.getUnidadesVendidas()));
        if (limite > 0 && lista.size() > limite) {
            return new ArrayList<>(lista.subList(0, limite));
        }
        return lista;
    }

    @Override
    @Transactional(readOnly = true)
    public GananciaPeriodoDto obtenerGanancias(Integer idVendedor, String periodo) {
        Set<Integer> misProductos = productosDelVendedor(idVendedor);

        List<PedidoEntity> pagados = new ArrayList<>(pedidoJpaRepository.findByEstado("PAGADO"));
        pagados.sort((a, b) -> {
            LocalDateTime fa = a.getFechaPedido() != null ? a.getFechaPedido() : LocalDateTime.MIN;
            LocalDateTime fb = b.getFechaPedido() != null ? b.getFechaPedido() : LocalDateTime.MIN;
            return fa.compareTo(fb);
        });

        BigDecimal ventasTotales = BigDecimal.ZERO;
        Map<String, BigDecimal[]> agrupado = new LinkedHashMap<>();

        for (PedidoEntity pedido : pagados) {
            BigDecimal montoPedido = BigDecimal.ZERO;
            for (DetallePedidoEntity det : detallePedidoJpaRepository.findByPedidoIdPedido(pedido.getIdPedido())) {
                if (misProductos.contains(det.getIdProducto())) {
                    montoPedido = montoPedido.add(det.getSubtotal());
                }
            }
            if (montoPedido.compareTo(BigDecimal.ZERO) <= 0) continue;

            BigDecimal ganancia = montoPedido.multiply(FACTOR_VENDEDOR).setScale(2, RoundingMode.HALF_UP);
            ventasTotales = ventasTotales.add(montoPedido);

            String etiqueta = etiquetaPeriodo(pedido.getFechaPedido(), periodo);
            BigDecimal[] acum = agrupado.getOrDefault(etiqueta, new BigDecimal[]{BigDecimal.ZERO, BigDecimal.ZERO});
            acum[0] = acum[0].add(ganancia);
            acum[1] = acum[1].add(montoPedido);
            agrupado.put(etiqueta, acum);
        }

        List<GananciaPeriodoDto.Punto> serie = new ArrayList<>();
        for (Map.Entry<String, BigDecimal[]> e : agrupado.entrySet()) {
            serie.add(new GananciaPeriodoDto.Punto(
                    e.getKey(),
                    e.getValue()[0].setScale(2, RoundingMode.HALF_UP),
                    e.getValue()[1].setScale(2, RoundingMode.HALF_UP)));
        }

        BigDecimal gananciaTotal = ventasTotales.multiply(FACTOR_VENDEDOR).setScale(2, RoundingMode.HALF_UP);
        return new GananciaPeriodoDto(gananciaTotal, ventasTotales.setScale(2, RoundingMode.HALF_UP), serie);
    }

    private String etiquetaPeriodo(LocalDateTime fecha, String periodo) {
        if (fecha == null) return "Sin fecha";
        LocalDate d = fecha.toLocalDate();
        switch (periodo == null ? "dia" : periodo.toLowerCase()) {
            case "anio":
            case "año":
                return String.valueOf(d.getYear());
            case "mes":
                return d.format(DateTimeFormatter.ofPattern("yyyy-MM"));
            case "semana":
                int semana = d.get(IsoFields.WEEK_OF_WEEK_BASED_YEAR);
                int anioSemana = d.get(IsoFields.WEEK_BASED_YEAR);
                return anioSemana + "-S" + String.format("%02d", semana);
            case "dia":
            default:
                return d.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        }
    }
}
