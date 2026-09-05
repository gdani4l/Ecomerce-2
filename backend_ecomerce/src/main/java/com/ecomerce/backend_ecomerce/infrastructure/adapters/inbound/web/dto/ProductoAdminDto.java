package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

import java.math.BigDecimal;
import java.util.List;

public class ProductoAdminDto {
    private Integer idProducto;
    private String nombre;
    private String nombreTienda;
    private BigDecimal precio;
    private Integer stock;
    private String estado;
    private List<ImagenDto> imagenes;

    public ProductoAdminDto(Integer idProducto, String nombre, String nombreTienda, BigDecimal precio,
                            Integer stock, String estado, List<ImagenDto> imagenes) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.nombreTienda = nombreTienda;
        this.precio = precio;
        this.stock = stock;
        this.estado = estado;
        this.imagenes = imagenes;
    }

    public Integer getIdProducto() { return idProducto; }
    public String getNombre() { return nombre; }
    public String getNombreTienda() { return nombreTienda; }
    public BigDecimal getPrecio() { return precio; }
    public Integer getStock() { return stock; }
    public String getEstado() { return estado; }
    public List<ImagenDto> getImagenes() { return imagenes; }

    public static class ImagenDto {
        private String urlImagen;
        public ImagenDto(String urlImagen) { this.urlImagen = urlImagen; }
        public String getUrlImagen() { return urlImagen; }
    }
}
