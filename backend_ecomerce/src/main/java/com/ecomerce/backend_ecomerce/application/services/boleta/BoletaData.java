package com.ecomerce.backend_ecomerce.application.services.boleta;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class BoletaData {
    public String rucEmisor;
    public String razonSocialEmisor;
    public String direccionEmisor;
    public String serieCorrelativo;
    public LocalDateTime fechaEmision;

    public String nombreCliente;
    public String docCliente;
    public String tipoDocCliente;

    public String tituloDestinatario;
    public String nombreTienda;

    public List<Linea> lineas;
    public BigDecimal opGravada;
    public BigDecimal igv;
    public BigDecimal total;
    public String totalEnLetras;
    public String metodoPago;

    public static class Linea {
        public int cantidad;
        public String descripcion;
        public BigDecimal precioUnitario;
        public BigDecimal importe;

        public Linea(int cantidad, String descripcion, BigDecimal precioUnitario, BigDecimal importe) {
            this.cantidad = cantidad;
            this.descripcion = descripcion;
            this.precioUnitario = precioUnitario;
            this.importe = importe;
        }
    }
}
