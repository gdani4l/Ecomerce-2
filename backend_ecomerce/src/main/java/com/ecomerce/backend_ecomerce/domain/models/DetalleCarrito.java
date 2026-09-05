package com.ecomerce.backend_ecomerce.domain.models;

import java.math.BigDecimal;

public class DetalleCarrito {
    private Integer idDetalleCarrito;
    private Integer idCarrito;
    private Producto producto;
    private Integer cantidad;
    private BigDecimal subtotal;

    public DetalleCarrito() {
    }

    public DetalleCarrito(Integer idDetalleCarrito, Integer idCarrito, Producto producto, Integer cantidad,
            BigDecimal subtotal) {
        this.idDetalleCarrito = idDetalleCarrito;
        this.idCarrito = idCarrito;
        this.producto = producto;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
    }

    public Integer getIdDetalleCarrito() {
        return idDetalleCarrito;
    }

    public void setIdDetalleCarrito(Integer idDetalleCarrito) {
        this.idDetalleCarrito = idDetalleCarrito;
    }

    public Integer getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(Integer idCarrito) {
        this.idCarrito = idCarrito;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }
}