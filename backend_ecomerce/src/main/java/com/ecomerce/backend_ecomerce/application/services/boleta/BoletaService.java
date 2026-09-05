package com.ecomerce.backend_ecomerce.application.services.boleta;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BoletaService {

    private final BoletaPdfService boletaPdfService;
    private final EmailService emailService;
    private final BoletaJpaRepository boletaJpaRepository;
    private final PedidoJpaRepository pedidoJpaRepository;
    private final DetallePedidoJpaRepository detallePedidoJpaRepository;
    private final ProductoJpaRepository productoJpaRepository;
    private final CompradorJpaRepository compradorJpaRepository;
    private final UsuarioJpaRepository usuarioJpaRepository;
    private final VendedorJpaRepository vendedorJpaRepository;
    private final PagoJpaRepository pagoJpaRepository;

    @Value("${emisor.ruc:20123456789}")
    private String rucEmisor;

    @Value("${emisor.razon-social:MARKETPLACE E-SHOP S.A.C.}")
    private String razonSocialEmisor;

    @Value("${emisor.direccion:Av. Javier Prado Este 123, San Isidro, Lima}")
    private String direccionEmisor;

    public BoletaService(BoletaPdfService boletaPdfService,
                         EmailService emailService,
                         BoletaJpaRepository boletaJpaRepository,
                         PedidoJpaRepository pedidoJpaRepository,
                         DetallePedidoJpaRepository detallePedidoJpaRepository,
                         ProductoJpaRepository productoJpaRepository,
                         CompradorJpaRepository compradorJpaRepository,
                         UsuarioJpaRepository usuarioJpaRepository,
                         VendedorJpaRepository vendedorJpaRepository,
                         PagoJpaRepository pagoJpaRepository) {
        this.boletaPdfService = boletaPdfService;
        this.emailService = emailService;
        this.boletaJpaRepository = boletaJpaRepository;
        this.pedidoJpaRepository = pedidoJpaRepository;
        this.detallePedidoJpaRepository = detallePedidoJpaRepository;
        this.productoJpaRepository = productoJpaRepository;
        this.compradorJpaRepository = compradorJpaRepository;
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.vendedorJpaRepository = vendedorJpaRepository;
        this.pagoJpaRepository = pagoJpaRepository;
    }

    @Async
    @Transactional
    public void emitirBoletas(Integer idPedido) {
        procesarBoletas(idPedido, true);
    }

    @Transactional
    public void emitirBoletas(Integer idPedido, boolean enviarCorreo) {
        procesarBoletas(idPedido, enviarCorreo);
    }

    private void procesarBoletas(Integer idPedido, boolean enviarCorreo) {
        if (!boletaJpaRepository.findByIdPedido(idPedido).isEmpty()) {
            return;
        }

        PedidoEntity pedido = pedidoJpaRepository.findById(idPedido).orElse(null);
        if (pedido == null) return;

        List<DetallePedidoEntity> detalles = detallePedidoJpaRepository.findByPedidoIdPedido(idPedido);
        if (detalles.isEmpty()) return;

        Map<Integer, ProductoEntity> productos = new HashMap<>();
        for (ProductoEntity p : productoJpaRepository.findAll()) {
            productos.put(p.getIdProducto(), p);
        }

        String metodoPago = "TARJETA";
        var pagos = pagoJpaRepository.findAll();
        for (PagoEntity pago : pagos) {
            if (pago.getPedido() != null && pago.getPedido().getIdPedido().equals(idPedido)) {
                metodoPago = pago.getMetodoPago();
                break;
            }
        }

        UsuarioEntity comprador = obtenerUsuarioComprador(pedido.getIdComprador());

        emitirBoletaComprador(pedido, detalles, productos, comprador, metodoPago, enviarCorreo);
        emitirBoletasVendedores(pedido, detalles, productos, comprador, metodoPago, enviarCorreo);
    }

    private UsuarioEntity obtenerUsuarioComprador(Integer idComprador) {
        CompradorEntity comprador = compradorJpaRepository.findById(idComprador).orElse(null);
        if (comprador == null) return null;
        return usuarioJpaRepository.findById(comprador.getIdUsuario()).orElse(null);
    }

    private void emitirBoletaComprador(PedidoEntity pedido, List<DetallePedidoEntity> detalles,
                                       Map<Integer, ProductoEntity> productos, UsuarioEntity comprador,
                                       String metodoPago, boolean enviarCorreo) {
        BoletaData data = new BoletaData();
        configurarEmisor(data);
        data.serieCorrelativo = "B001-" + String.format("%08d", pedido.getIdPedido());
        data.fechaEmision = pedido.getFechaPedido() != null ? pedido.getFechaPedido() : LocalDateTime.now();
        data.metodoPago = metodoPago;

        if (comprador != null) {
            data.nombreCliente = ((comprador.getPrimerNombre() != null ? comprador.getPrimerNombre() : "") + " "
                    + (comprador.getApellidoPaterno() != null ? comprador.getApellidoPaterno() : "")
                    + " " + (comprador.getApellidoMaterno() != null ? comprador.getApellidoMaterno() : "")).trim();
            data.tipoDocCliente = "DNI";
            data.docCliente = "-";
        } else {
            data.nombreCliente = "CLIENTE VARIOS";
            data.tipoDocCliente = "DNI";
            data.docCliente = "-";
        }

        data.lineas = new ArrayList<>();
        for (DetallePedidoEntity det : detalles) {
            ProductoEntity prod = productos.get(det.getIdProducto());
            String nombre = prod != null ? prod.getNombre() : "Producto #" + det.getIdProducto();
            data.lineas.add(new BoletaData.Linea(det.getCantidad(), nombre,
                    det.getPrecioUnitario(), det.getSubtotal()));
        }

        data.opGravada = pedido.getSubtotal();
        data.igv = pedido.getIgv();
        data.total = pedido.getTotal();
        data.totalEnLetras = NumeroALetras.convertir(pedido.getTotal());

        byte[] pdf = boletaPdfService.generar(data);

        guardarBoleta(pedido.getIdPedido(), "COMPRADOR", null, data.serieCorrelativo,
                data.nombreCliente, comprador != null ? comprador.getCorreo() : null, pedido.getTotal(), pdf);

        if (enviarCorreo && comprador != null && comprador.getCorreo() != null) {
            String cuerpo = construirCorreoComprador(data.nombreCliente, pedido.getIdPedido(), pedido.getTotal());
            emailService.enviarBoleta(comprador.getCorreo(),
                    "Boleta de tu compra #" + pedido.getIdPedido() + " - E-SHOP",
                    cuerpo, pdf, "Boleta-" + data.serieCorrelativo + ".pdf");
        }
    }

    private void emitirBoletasVendedores(PedidoEntity pedido, List<DetallePedidoEntity> detalles,
                                         Map<Integer, ProductoEntity> productos, UsuarioEntity comprador,
                                         String metodoPago, boolean enviarCorreo) {
        Map<Integer, List<DetallePedidoEntity>> porVendedor = new HashMap<>();
        for (DetallePedidoEntity det : detalles) {
            ProductoEntity prod = productos.get(det.getIdProducto());
            if (prod == null) continue;
            porVendedor.computeIfAbsent(prod.getIdVendedor(), k -> new ArrayList<>()).add(det);
        }

        for (Map.Entry<Integer, List<DetallePedidoEntity>> entry : porVendedor.entrySet()) {
            Integer idVendedor = entry.getKey();
            List<DetallePedidoEntity> susDetalles = entry.getValue();

            VendedorEntity vendedor = vendedorJpaRepository.findById(idVendedor).orElse(null);
            if (vendedor == null) continue;
            UsuarioEntity usuarioVendedor = usuarioJpaRepository.findById(vendedor.getIdUsuario()).orElse(null);

            BigDecimal subtotal = BigDecimal.ZERO;
            for (DetallePedidoEntity det : susDetalles) {
                subtotal = subtotal.add(det.getSubtotal());
            }
            BigDecimal igv = subtotal.multiply(new BigDecimal("0.18")).setScale(2, java.math.RoundingMode.HALF_UP);
            BigDecimal total = subtotal.add(igv).setScale(2, java.math.RoundingMode.HALF_UP);

            BoletaData data = new BoletaData();
            configurarEmisor(data);
            data.serieCorrelativo = "BV" + String.format("%03d", idVendedor) + "-"
                    + String.format("%08d", pedido.getIdPedido());
            data.fechaEmision = pedido.getFechaPedido() != null ? pedido.getFechaPedido() : LocalDateTime.now();
            data.metodoPago = metodoPago;
            data.nombreTienda = vendedor.getNombreTienda();

            data.nombreCliente = comprador != null
                    ? ((comprador.getPrimerNombre() != null ? comprador.getPrimerNombre() : "") + " "
                    + (comprador.getApellidoPaterno() != null ? comprador.getApellidoPaterno() : "")).trim()
                    : "CLIENTE VARIOS";
            data.tipoDocCliente = "DNI";
            data.docCliente = "-";

            data.lineas = new ArrayList<>();
            for (DetallePedidoEntity det : susDetalles) {
                ProductoEntity prod = productos.get(det.getIdProducto());
                String nombre = prod != null ? prod.getNombre() : "Producto #" + det.getIdProducto();
                data.lineas.add(new BoletaData.Linea(det.getCantidad(), nombre,
                        det.getPrecioUnitario(), det.getSubtotal()));
            }

            data.opGravada = subtotal.setScale(2, java.math.RoundingMode.HALF_UP);
            data.igv = igv;
            data.total = total;
            data.totalEnLetras = NumeroALetras.convertir(total);

            byte[] pdf = boletaPdfService.generar(data);

            guardarBoleta(pedido.getIdPedido(), "VENDEDOR", idVendedor, data.serieCorrelativo,
                    vendedor.getNombreTienda(),
                    usuarioVendedor != null ? usuarioVendedor.getCorreo() : null, total, pdf);

            if (enviarCorreo && usuarioVendedor != null && usuarioVendedor.getCorreo() != null) {
                String cuerpo = construirCorreoVendedor(vendedor.getNombreTienda(), pedido.getIdPedido(), total);
                emailService.enviarBoleta(usuarioVendedor.getCorreo(),
                        "¡Vendiste productos! Pedido #" + pedido.getIdPedido() + " - E-SHOP",
                        cuerpo, pdf, "Venta-" + data.serieCorrelativo + ".pdf");
            }
        }
    }

    private void configurarEmisor(BoletaData data) {
        data.rucEmisor = rucEmisor;
        data.razonSocialEmisor = razonSocialEmisor;
        data.direccionEmisor = direccionEmisor;
    }

    private void guardarBoleta(Integer idPedido, String tipo, Integer idVendedor, String serie,
                               String nombreDest, String correoDest, BigDecimal total, byte[] pdf) {
        BoletaEntity boleta = new BoletaEntity();
        boleta.setIdPedido(idPedido);
        boleta.setTipo(tipo);
        boleta.setIdVendedor(idVendedor);
        boleta.setSerieCorrelativo(serie);
        boleta.setNombreDestinatario(nombreDest);
        boleta.setCorreoDestinatario(correoDest);
        boleta.setTotal(total);
        boleta.setFechaEmision(LocalDateTime.now());
        boleta.setArchivoPdf(pdf);
        boletaJpaRepository.save(boleta);
    }

    private String construirCorreoComprador(String nombre, Integer idPedido, BigDecimal total) {
        return "<div style='font-family:Segoe UI,Arial,sans-serif;color:#333'>"
                + "<h2 style='color:#0d3c78'>¡Gracias por tu compra, " + nombre + "!</h2>"
                + "<p>Tu pedido <strong>#" + idPedido + "</strong> fue procesado correctamente.</p>"
                + "<p>Adjuntamos tu <strong>boleta de venta electrónica</strong> por un total de "
                + "<strong>S/ " + String.format("%,.2f", total) + "</strong>.</p>"
                + "<p>Puedes revisar el detalle en la sección <em>Mis Compras</em> de tu cuenta.</p>"
                + "<hr style='border:none;border-top:1px solid #eee'>"
                + "<p style='font-size:12px;color:#888'>E-SHOP Marketplace - Este es un correo automático.</p>"
                + "</div>";
    }

    private String construirCorreoVendedor(String tienda, Integer idPedido, BigDecimal total) {
        return "<div style='font-family:Segoe UI,Arial,sans-serif;color:#333'>"
                + "<h2 style='color:#0d3c78'>¡Felicidades, " + tienda + "!</h2>"
                + "<p>Se vendieron productos de tu tienda en el pedido <strong>#" + idPedido + "</strong>.</p>"
                + "<p>El monto correspondiente a tus productos es de "
                + "<strong>S/ " + String.format("%,.2f", total) + "</strong> (recuerda que recibes el 90%)."
                + "</p>"
                + "<p>Adjuntamos el comprobante con el detalle de tus productos vendidos.</p>"
                + "<hr style='border:none;border-top:1px solid #eee'>"
                + "<p style='font-size:12px;color:#888'>E-SHOP Marketplace - Este es un correo automático.</p>"
                + "</div>";
    }
}
