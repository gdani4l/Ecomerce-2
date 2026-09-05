package com.ecomerce.backend_ecomerce.domain.models;

import java.time.LocalDateTime;

public class Carrito {
    private Integer idCarrito;
    private Integer idComprador;
    private LocalDateTime fechaCreacion;
    private String estado;

    public Carrito() {
    }

    public Carrito(Integer idCarrito, Integer idComprador, LocalDateTime fechaCreacion, String estado) {
        this.idCarrito = idCarrito;
        this.idComprador = idComprador;
        this.fechaCreacion = fechaCreacion;
        this.estado = estado;
    }

    public Integer getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(Integer idCarrito) {
        this.idCarrito = idCarrito;
    }

    public Integer getIdComprador() {
        return idComprador;
    }

    public void setIdComprador(Integer idComprador) {
        this.idComprador = idComprador;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}