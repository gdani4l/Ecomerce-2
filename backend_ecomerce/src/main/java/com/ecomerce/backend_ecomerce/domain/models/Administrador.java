package com.ecomerce.backend_ecomerce.domain.models;

public class Administrador {
    private Integer idAdministrador;
    private Usuario usuario;

    public Administrador() {
    }

    public Administrador(Integer idAdministrador, Usuario usuario) {
        this.idAdministrador = idAdministrador;
        this.usuario = usuario;
    }

    public Integer getIdAdministrador() {
        return idAdministrador;
    }

    public void setIdAdministrador(Integer idAdministrador) {
        this.idAdministrador = idAdministrador;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}