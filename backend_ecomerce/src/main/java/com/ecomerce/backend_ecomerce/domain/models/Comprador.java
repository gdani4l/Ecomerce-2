package com.ecomerce.backend_ecomerce.domain.models;

public class Comprador {
    private Integer idComprador;
    private Usuario usuario;

    public Comprador() {
    }

    public Comprador(Integer idComprador, Usuario usuario) {
        this.idComprador = idComprador;
        this.usuario = usuario;
    }

    public Integer getIdComprador() {
        return idComprador;
    }

    public void setIdComprador(Integer idComprador) {
        this.idComprador = idComprador;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

}
