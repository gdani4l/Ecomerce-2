package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

import java.math.BigDecimal;

public class ProductoTopDto {
    private Integer idProducto;
    private String nombre;
    private String nombreTienda;
    private long unidadesVendidas;
    private BigDecimal ingresoTotal;

    public ProductoTopDto(Integer idProducto, String nombre, String nombreTienda,
                          long unidadesVendidas, BigDecimal ingresoTotal) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.nombreTienda = nombreTienda;
        this.unidadesVendidas = unidadesVendidas;
        this.ingresoTotal = ingresoTotal;
    }

    public Integer getIdProducto() { return idProducto; }
    public String getNombre() { return nombre; }
    public String getNombreTienda() { return nombreTienda; }
    public long getUnidadesVendidas() { return unidadesVendidas; }
    public BigDecimal getIngresoTotal() { return ingresoTotal; }
}
