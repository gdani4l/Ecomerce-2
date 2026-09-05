package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.GananciasDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoTopDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.UsuarioAdminDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VentaVendedorDto;
import com.ecomerce.backend_ecomerce.ports.outbound.AdminReportePort;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Component
public class AdminReportePersistenceAdapter implements AdminReportePort {

    private final PedidoJpaRepository pedidoJpaRepository;
    private final DetallePedidoJpaRepository detallePedidoJpaRepository;
    private final ProductoJpaRepository productoJpaRepository;
    private final VendedorJpaRepository vendedorJpaRepository;
    private final UsuarioJpaRepository usuarioJpaRepository;
    private final SolicitudProductoJpaRepository solicitudProductoJpaRepository;

    public AdminReportePersistenceAdapter(PedidoJpaRepository pedidoJpaRepository,
                                          DetallePedidoJpaRepository detallePedidoJpaRepository,
                                          ProductoJpaRepository productoJpaRepository,
                                          VendedorJpaRepository vendedorJpaRepository,
                                          UsuarioJpaRepository usuarioJpaRepository,
                                          SolicitudProductoJpaRepository solicitudProductoJpaRepository) {
        this.pedidoJpaRepository = pedidoJpaRepository;
        this.detallePedidoJpaRepository = detallePedidoJpaRepository;
        this.productoJpaRepository = productoJpaRepository;
        this.vendedorJpaRepository = vendedorJpaRepository;
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.solicitudProductoJpaRepository = solicitudProductoJpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<VentaVendedorDto> obtenerVentasPorVendedor() {
        Map<Integer, Integer> productoAVendedor = mapaProductoVendedor();

        Map<Integer, BigDecimal> totalPorVendedor = new HashMap<>();
        Map<Integer, Long> unidadesPorVendedor = new HashMap<>();

        for (PedidoEntity pedido : pedidoJpaRepository.findByEstado("PAGADO")) {
            for (DetallePedidoEntity det : detallePedidoJpaRepository.findByPedidoIdPedido(pedido.getIdPedido())) {
                Integer idVendedor = productoAVendedor.get(det.getIdProducto());
                if (idVendedor == null) continue;
                totalPorVendedor.merge(idVendedor, det.getSubtotal(), BigDecimal::add);
                unidadesPorVendedor.merge(idVendedor, (long) det.getCantidad(), Long::sum);
            }
        }

        List<VentaVendedorDto> resultado = new ArrayList<>();
        for (VendedorEntity vendedor : vendedorJpaRepository.findAll()) {
            BigDecimal total = totalPorVendedor.getOrDefault(vendedor.getIdVendedor(), BigDecimal.ZERO)
                    .setScale(2, RoundingMode.HALF_UP);
            long unidades = unidadesPorVendedor.getOrDefault(vendedor.getIdVendedor(), 0L);
            BigDecimal pagoVendedor = total.multiply(new BigDecimal("0.90")).setScale(2, RoundingMode.HALF_UP);
            BigDecimal comisionTienda = total.multiply(new BigDecimal("0.10")).setScale(2, RoundingMode.HALF_UP);

            resultado.add(new VentaVendedorDto(vendedor.getIdVendedor(), vendedor.getNombreTienda(),
                    total, pagoVendedor, comisionTienda, unidades));
        }
        resultado.sort((a, b) -> b.getTotalVendido().compareTo(a.getTotalVendido()));
        return resultado;
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioAdminDto> listarUsuarios() {
        List<UsuarioAdminDto> lista = new ArrayList<>();
        for (UsuarioEntity u : usuarioJpaRepository.findAll()) {
            String nombre = ((u.getPrimerNombre() != null ? u.getPrimerNombre() : "") + " " +
                    (u.getApellidoPaterno() != null ? u.getApellidoPaterno() : "")).trim();
            boolean esVendedor = vendedorJpaRepository.findByIdUsuario(u.getIdUsuario()).isPresent();
            String estado = u.getEstado() != null ? u.getEstado() : "ACTIVO";
            lista.add(new UsuarioAdminDto(u.getIdUsuario(), nombre, u.getCorreo(), estado, esVendedor));
        }
        return lista;
    }

    @Override
    @Transactional
    public void cambiarEstadoUsuario(Integer idUsuario, String estado) {
        UsuarioEntity usuario = usuarioJpaRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + idUsuario));
        usuario.setEstado(estado);
        usuarioJpaRepository.save(usuario);
    }

    @Override
    @Transactional(readOnly = true)
    public GananciasDto obtenerGanancias(String periodo) {
        List<PedidoEntity> pagados = pedidoJpaRepository.findByEstado("PAGADO");

        BigDecimal ventasTotales = BigDecimal.ZERO;

        Map<String, BigDecimal[]> agrupado = new LinkedHashMap<>();

        pagados.sort((a, b) -> {
            LocalDateTime fa = a.getFechaPedido() != null ? a.getFechaPedido() : LocalDateTime.MIN;
            LocalDateTime fb = b.getFechaPedido() != null ? b.getFechaPedido() : LocalDateTime.MIN;
            return fa.compareTo(fb);
        });

        for (PedidoEntity pedido : pagados) {
            BigDecimal venta = pedido.getTotal() != null ? pedido.getTotal() : BigDecimal.ZERO;
            BigDecimal comision = venta.multiply(new BigDecimal("0.10")).setScale(2, RoundingMode.HALF_UP);
            ventasTotales = ventasTotales.add(venta);

            String etiqueta = etiquetaPeriodo(pedido.getFechaPedido(), periodo);
            BigDecimal[] acum = agrupado.getOrDefault(etiqueta, new BigDecimal[]{BigDecimal.ZERO, BigDecimal.ZERO});
            acum[0] = acum[0].add(comision);
            acum[1] = acum[1].add(venta);
            agrupado.put(etiqueta, acum);
        }

        List<GananciasDto.PuntoSerie> serie = new ArrayList<>();
        for (Map.Entry<String, BigDecimal[]> e : agrupado.entrySet()) {
            serie.add(new GananciasDto.PuntoSerie(
                    e.getKey(),
                    e.getValue()[0].setScale(2, RoundingMode.HALF_UP),
                    e.getValue()[1].setScale(2, RoundingMode.HALF_UP)));
        }

        BigDecimal comisionTotal = ventasTotales.multiply(new BigDecimal("0.10")).setScale(2, RoundingMode.HALF_UP);
        return new GananciasDto(comisionTotal,
                ventasTotales.setScale(2, RoundingMode.HALF_UP),
                pagados.size(),
                serie);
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

    @Override
    @Transactional(readOnly = true)
    public List<ProductoTopDto> obtenerProductosMasVendidos(int limite) {
        Map<Integer, Long> unidades = new HashMap<>();
        Map<Integer, BigDecimal> ingreso = new HashMap<>();

        for (PedidoEntity pedido : pedidoJpaRepository.findByEstado("PAGADO")) {
            for (DetallePedidoEntity det : detallePedidoJpaRepository.findByPedidoIdPedido(pedido.getIdPedido())) {
                unidades.merge(det.getIdProducto(), (long) det.getCantidad(), Long::sum);
                ingreso.merge(det.getIdProducto(), det.getSubtotal(), BigDecimal::add);
            }
        }

        Map<Integer, String> nombreProducto = new HashMap<>();
        Map<Integer, Integer> productoAVendedor = new HashMap<>();
        for (ProductoEntity p : productoJpaRepository.findAll()) {
            nombreProducto.put(p.getIdProducto(), p.getNombre());
            productoAVendedor.put(p.getIdProducto(), p.getIdVendedor());
        }
        Map<Integer, String> tiendaPorVendedor = new HashMap<>();
        for (VendedorEntity v : vendedorJpaRepository.findAll()) {
            tiendaPorVendedor.put(v.getIdVendedor(), v.getNombreTienda());
        }

        List<ProductoTopDto> lista = new ArrayList<>();
        for (Map.Entry<Integer, Long> e : unidades.entrySet()) {
            Integer idProd = e.getKey();
            Integer idVend = productoAVendedor.get(idProd);
            String tienda = idVend != null ? tiendaPorVendedor.getOrDefault(idVend, "—") : "—";
            lista.add(new ProductoTopDto(
                    idProd,
                    nombreProducto.getOrDefault(idProd, "Producto #" + idProd),
                    tienda,
                    e.getValue(),
                    ingreso.getOrDefault(idProd, BigDecimal.ZERO).setScale(2, RoundingMode.HALF_UP)));
        }
        lista.sort((a, b) -> Long.compare(b.getUnidadesVendidas(), a.getUnidadesVendidas()));
        if (limite > 0 && lista.size() > limite) {
            return new ArrayList<>(lista.subList(0, limite));
        }
        return lista;
    }

    @Override
    @Transactional(readOnly = true)
    public List<com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoAdminDto> listarProductosConTienda() {
        Map<Integer, String> tiendaPorVendedor = new HashMap<>();
        for (VendedorEntity v : vendedorJpaRepository.findAll()) {
            tiendaPorVendedor.put(v.getIdVendedor(), v.getNombreTienda());
        }

        List<com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoAdminDto> lista = new ArrayList<>();
        for (ProductoEntity p : productoJpaRepository.findAll()) {
            String tienda = tiendaPorVendedor.getOrDefault(p.getIdVendedor(), "—");

            List<com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoAdminDto.ImagenDto> imgs = new ArrayList<>();
            if (p.getImagenes() != null) {
                p.getImagenes().forEach(img ->
                        imgs.add(new com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoAdminDto.ImagenDto(img.getUrlImagen())));
            }

            lista.add(new com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoAdminDto(
                    p.getIdProducto(), p.getNombre(), tienda, p.getPrecio(),
                    p.getStock(), p.getEstado(), imgs));
        }
        lista.sort((a, b) -> a.getNombre().compareToIgnoreCase(b.getNombre()));
        return lista;
    }

    @Override
    @Transactional(readOnly = true)
    public long contarSolicitudesPendientes() {
        return solicitudProductoJpaRepository.findAll().stream()
                .filter(s -> "PENDIENTE".equalsIgnoreCase(s.getEstado()))
                .count();
    }

    private Map<Integer, Integer> mapaProductoVendedor() {
        Map<Integer, Integer> m = new HashMap<>();
        for (ProductoEntity p : productoJpaRepository.findAll()) {
            m.put(p.getIdProducto(), p.getIdVendedor());
        }
        return m;
    }
}
