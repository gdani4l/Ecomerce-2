package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

import java.math.BigDecimal;

public class VentaVendedorDto {
    private Integer idVendedor;
    private String nombreTienda;
    private BigDecimal totalVendido;
    private BigDecimal pagoVendedor;
    private BigDecimal comisionTienda;
    private long unidadesVendidas;

    public VentaVendedorDto(Integer idVendedor, String nombreTienda, BigDecimal totalVendido,
                            BigDecimal pagoVendedor, BigDecimal comisionTienda, long unidadesVendidas) {
        this.idVendedor = idVendedor;
        this.nombreTienda = nombreTienda;
        this.totalVendido = totalVendido;
        this.pagoVendedor = pagoVendedor;
        this.comisionTienda = comisionTienda;
        this.unidadesVendidas = unidadesVendidas;
    }

    public Integer getIdVendedor() { return idVendedor; }
    public String getNombreTienda() { return nombreTienda; }
    public BigDecimal getTotalVendido() { return totalVendido; }
    public BigDecimal getPagoVendedor() { return pagoVendedor; }
    public BigDecimal getComisionTienda() { return comisionTienda; }
    public long getUnidadesVendidas() { return unidadesVendidas; }
}
