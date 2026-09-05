package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class VendedorReporteDtos {

    public static class ResumenVendedorDto {
        private BigDecimal totalVendido;
        private BigDecimal gananciaNeta;
        private BigDecimal comisionTienda;
        private long unidadesVendidas;
        private long pedidosConSusProductos;

        public ResumenVendedorDto(BigDecimal totalVendido, BigDecimal gananciaNeta, BigDecimal comisionTienda,
                                  long unidadesVendidas, long pedidosConSusProductos) {
            this.totalVendido = totalVendido;
            this.gananciaNeta = gananciaNeta;
            this.comisionTienda = comisionTienda;
            this.unidadesVendidas = unidadesVendidas;
            this.pedidosConSusProductos = pedidosConSusProductos;
        }

        public BigDecimal getTotalVendido() { return totalVendido; }
        public BigDecimal getGananciaNeta() { return gananciaNeta; }
        public BigDecimal getComisionTienda() { return comisionTienda; }
        public long getUnidadesVendidas() { return unidadesVendidas; }
        public long getPedidosConSusProductos() { return pedidosConSusProductos; }
    }

    public static class VentaHistorialDto {
        private Integer idPedido;
        private LocalDateTime fecha;
        private String estado;
        private long unidades;
        private BigDecimal montoVendido;
        private BigDecimal gananciaNeta;

        public VentaHistorialDto(Integer idPedido, LocalDateTime fecha, String estado, long unidades,
                                 BigDecimal montoVendido, BigDecimal gananciaNeta) {
            this.idPedido = idPedido;
            this.fecha = fecha;
            this.estado = estado;
            this.unidades = unidades;
            this.montoVendido = montoVendido;
            this.gananciaNeta = gananciaNeta;
        }

        public Integer getIdPedido() { return idPedido; }
        public LocalDateTime getFecha() { return fecha; }
        public String getEstado() { return estado; }
        public long getUnidades() { return unidades; }
        public BigDecimal getMontoVendido() { return montoVendido; }
        public BigDecimal getGananciaNeta() { return gananciaNeta; }
    }

    public static class ProductoVendedorTopDto {
        private Integer idProducto;
        private String nombre;
        private long unidadesVendidas;
        private BigDecimal ingresoTotal;

        public ProductoVendedorTopDto(Integer idProducto, String nombre, long unidadesVendidas, BigDecimal ingresoTotal) {
            this.idProducto = idProducto;
            this.nombre = nombre;
            this.unidadesVendidas = unidadesVendidas;
            this.ingresoTotal = ingresoTotal;
        }

        public Integer getIdProducto() { return idProducto; }
        public String getNombre() { return nombre; }
        public long getUnidadesVendidas() { return unidadesVendidas; }
        public BigDecimal getIngresoTotal() { return ingresoTotal; }
    }

    public static class GananciaPeriodoDto {
        private BigDecimal gananciaTotal;
        private BigDecimal ventasTotales;
        private List<Punto> serie;

        public GananciaPeriodoDto(BigDecimal gananciaTotal, BigDecimal ventasTotales, List<Punto> serie) {
            this.gananciaTotal = gananciaTotal;
            this.ventasTotales = ventasTotales;
            this.serie = serie;
        }

        public BigDecimal getGananciaTotal() { return gananciaTotal; }
        public BigDecimal getVentasTotales() { return ventasTotales; }
        public List<Punto> getSerie() { return serie; }

        public static class Punto {
            private String etiqueta;
            private BigDecimal ganancia;
            private BigDecimal ventas;

            public Punto(String etiqueta, BigDecimal ganancia, BigDecimal ventas) {
                this.etiqueta = etiqueta;
                this.ganancia = ganancia;
                this.ventas = ventas;
            }

            public String getEtiqueta() { return etiqueta; }
            public BigDecimal getGanancia() { return ganancia; }
            public BigDecimal getVentas() { return ventas; }
        }
    }
}
