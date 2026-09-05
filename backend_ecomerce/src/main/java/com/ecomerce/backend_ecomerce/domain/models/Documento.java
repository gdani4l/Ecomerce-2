package com.ecomerce.backend_ecomerce.domain.models;

public class Documento {

    private Integer idDocumento;
    private Integer idUsuario;
    private String tipoDocumento;
    private String numeroDocumento;

    public Documento() {
    }

    public Documento(Integer idDocumento, Integer idUsuario, String tipoDocumento, String numeroDocumento) {
        this.idDocumento = idDocumento;
        this.idUsuario = idUsuario;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
    }

    public Integer getIdDocumento() {
        return idDocumento;
    }

    public void setIdDocumento(Integer idDocumento) {
        this.idDocumento = idDocumento;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }
}