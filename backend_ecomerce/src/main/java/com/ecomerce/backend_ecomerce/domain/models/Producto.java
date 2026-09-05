package com.ecomerce.backend_ecomerce.domain.models;

import java.math.BigDecimal;

public class Producto {
    private Integer idProducto;
    private Integer idVendedor;
    private Integer idCategoria;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private String estado;
    private java.util.List<ProductoImagen> imagenes = new java.util.ArrayList<>();

    public Producto() {
    }

    public Producto(Integer idProducto, Integer idVendedor, Integer idCategoria, String nombre,
            String descripcion, BigDecimal precio, Integer stock, String estado) {
        this.idProducto = idProducto;
        this.idVendedor = idVendedor;
        this.idCategoria = idCategoria;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.estado = estado;
    }

    public Integer getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Integer idProducto) {
        this.idProducto = idProducto;
    }

    public Integer getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(Integer idVendedor) {
        this.idVendedor = idVendedor;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public java.util.List<ProductoImagen> getImagenes() {
        return imagenes;
    }

    public void setImagenes(java.util.List<ProductoImagen> imagenes) {
        this.imagenes = imagenes;
    }
}