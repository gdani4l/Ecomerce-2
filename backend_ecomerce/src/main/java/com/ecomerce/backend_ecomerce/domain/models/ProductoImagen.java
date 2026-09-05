package com.ecomerce.backend_ecomerce.domain.models;

public class ProductoImagen {
    private Integer idImagen;
    private String urlImagen;

    public ProductoImagen() {
    }

    public ProductoImagen(Integer idImagen, String urlImagen) {
        this.idImagen = idImagen;
        this.urlImagen = urlImagen;
    }

    public Integer getIdImagen() {
        return idImagen;
    }

    public void setIdImagen(Integer idImagen) {
        this.idImagen = idImagen;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }
}