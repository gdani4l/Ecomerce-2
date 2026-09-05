package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import jakarta.persistence.*;

@Entity
@Table(name = "solicitud_producto_imagen")
public class SolicitudProductoImagenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_imagen_solicitud")
    private Integer idImagenSolicitud;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_solicitud", nullable = false)
    private SolicitudProductoEntity solicitud;

    @Column(name = "url_imagen", nullable = false, length = 255)
    private String urlImagen;

    public SolicitudProductoImagenEntity() {
    }

    public Integer getIdImagenSolicitud() {
        return idImagenSolicitud;
    }

    public void setIdImagenSolicitud(Integer idImagenSolicitud) {
        this.idImagenSolicitud = idImagenSolicitud;
    }

    public SolicitudProductoEntity getSolicitud() {
        return solicitud;
    }

    public void setSolicitud(SolicitudProductoEntity solicitud) {
        this.solicitud = solicitud;
    }

    public String getUrlImagen() {
        return urlImagen;
    }

    public void setUrlImagen(String urlImagen) {
        this.urlImagen = urlImagen;
    }
}