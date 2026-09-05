package com.ecomerce.backend_ecomerce.domain.models;

public class SolicitudProductoImagen {
    private Integer idImagenSolicitud;
    private Integer idSolicitud;
    private String urlImagen;

    public SolicitudProductoImagen() {
    }

    public SolicitudProductoImagen(Integer idImagenSolicitud, Integer idSolicitud, String urlImagen) {
        this.idImagenSolicitud = idImagenSolicitud;
        this.idSolicitud = idSolicitud;
        this.urlImagen = urlImagen;
    }

    public Integer getIdImagenSolicitud() {
        return idImagenSolicitud;
    }

    public void setIdImagenSolicitud(Integer idImagenSolicitud) {
        this.idImagenSolicitud = idImagenSolicitud;
    }

    public Integer getIdSolicitud() {
        return idSolicitud;
    }

    public void setIdSolicitud(Integer idSolicitud) {
        this.idSolicitud = idSolicitud;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }
}