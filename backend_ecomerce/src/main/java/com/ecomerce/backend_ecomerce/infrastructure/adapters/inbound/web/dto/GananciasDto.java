package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

import java.math.BigDecimal;
import java.util.List;

public class GananciasDto {

    private BigDecimal comisionTotal;
    private BigDecimal ventasTotales;
    private long pedidosPagados;

    private List<PuntoSerie> serie;

    public GananciasDto(BigDecimal comisionTotal, BigDecimal ventasTotales,
                        long pedidosPagados, List<PuntoSerie> serie) {
        this.comisionTotal = comisionTotal;
        this.ventasTotales = ventasTotales;
        this.pedidosPagados = pedidosPagados;
        this.serie = serie;
    }

    public BigDecimal getComisionTotal() { return comisionTotal; }
    public BigDecimal getVentasTotales() { return ventasTotales; }
    public long getPedidosPagados() { return pedidosPagados; }
    public List<PuntoSerie> getSerie() { return serie; }

    public static class PuntoSerie {
        private String etiqueta;
        private BigDecimal comision;
        private BigDecimal ventas;

        public PuntoSerie(String etiqueta, BigDecimal comision, BigDecimal ventas) {
            this.etiqueta = etiqueta;
            this.comision = comision;
            this.ventas = ventas;
        }

        public String getEtiqueta() { return etiqueta; }
        public BigDecimal getComision() { return comision; }
        public BigDecimal getVentas() { return ventas; }
    }
}
