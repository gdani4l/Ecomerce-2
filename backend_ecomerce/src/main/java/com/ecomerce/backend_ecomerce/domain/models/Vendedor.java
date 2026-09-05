package com.ecomerce.backend_ecomerce.domain.models;

public class Vendedor {
    private Integer idVendedor;
    private Usuario usuario;
    private String nombreTienda;
    private Double reputacion;

    public Vendedor() {
    }

    public Vendedor(Integer idVendedor, Usuario usuario, String nombreTienda, Double reputacion) {
        this.idVendedor = idVendedor;
        this.usuario = usuario;
        this.nombreTienda = nombreTienda;
        this.reputacion = reputacion;
    }

    public Integer getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(Integer idVendedor) {
        this.idVendedor = idVendedor;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public String getNombreTienda() {
        return nombreTienda;
    }

    public void setNombreTienda(String nombreTienda) {
        this.nombreTienda = nombreTienda;
    }

    public Double getReputacion() {
        return reputacion;
    }

    public void setReputacion(Double reputacion) {
        this.reputacion = reputacion;
    }

}
