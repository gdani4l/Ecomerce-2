package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class CompraDto {
    private Integer idPedido;
    private LocalDateTime fechaPedido;
    private BigDecimal subtotal;
    private BigDecimal igv;
    private BigDecimal total;
    private String estado;
    private String metodoPago;
    private List<ItemCompraDto> items;

    public CompraDto(Integer idPedido, LocalDateTime fechaPedido, BigDecimal subtotal, BigDecimal igv,
                     BigDecimal total, String estado, String metodoPago, List<ItemCompraDto> items) {
        this.idPedido = idPedido;
        this.fechaPedido = fechaPedido;
        this.subtotal = subtotal;
        this.igv = igv;
        this.total = total;
        this.estado = estado;
        this.metodoPago = metodoPago;
        this.items = items;
    }

    public Integer getIdPedido() { return idPedido; }
    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public BigDecimal getSubtotal() { return subtotal; }
    public BigDecimal getIgv() { return igv; }
    public BigDecimal getTotal() { return total; }
    public String getEstado() { return estado; }
    public String getMetodoPago() { return metodoPago; }
    public List<ItemCompraDto> getItems() { return items; }

    public static class ItemCompraDto {
        private Integer idProducto;
        private String nombreProducto;
        private String urlImagen;
        private Integer cantidad;
        private BigDecimal precioUnitario;
        private BigDecimal subtotal;

        public ItemCompraDto(Integer idProducto, String nombreProducto, String urlImagen,
                             Integer cantidad, BigDecimal precioUnitario, BigDecimal subtotal) {
            this.idProducto = idProducto;
            this.nombreProducto = nombreProducto;
            this.urlImagen = urlImagen;
            this.cantidad = cantidad;
            this.precioUnitario = precioUnitario;
            this.subtotal = subtotal;
        }

        public Integer getIdProducto() { return idProducto; }
        public String getNombreProducto() { return nombreProducto; }
        public String getUrlImagen() { return urlImagen; }
        public Integer getCantidad() { return cantidad; }
        public BigDecimal getPrecioUnitario() { return precioUnitario; }
        public BigDecimal getSubtotal() { return subtotal; }
    }
}
