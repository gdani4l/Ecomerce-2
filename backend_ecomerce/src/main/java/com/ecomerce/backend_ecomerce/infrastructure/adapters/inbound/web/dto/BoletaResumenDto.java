package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BoletaResumenDto {
    private Integer idBoleta;
    private Integer idPedido;
    private String tipo;
    private Integer idVendedor;
    private String serieCorrelativo;
    private String nombreDestinatario;
    private String correoDestinatario;
    private BigDecimal total;
    private LocalDateTime fechaEmision;

    public BoletaResumenDto(Integer idBoleta, Integer idPedido, String tipo, Integer idVendedor,
                            String serieCorrelativo, String nombreDestinatario, String correoDestinatario,
                            BigDecimal total, LocalDateTime fechaEmision) {
        this.idBoleta = idBoleta;
        this.idPedido = idPedido;
        this.tipo = tipo;
        this.idVendedor = idVendedor;
        this.serieCorrelativo = serieCorrelativo;
        this.nombreDestinatario = nombreDestinatario;
        this.correoDestinatario = correoDestinatario;
        this.total = total;
        this.fechaEmision = fechaEmision;
    }

    public Integer getIdBoleta() { return idBoleta; }
    public Integer getIdPedido() { return idPedido; }
    public String getTipo() { return tipo; }
    public Integer getIdVendedor() { return idVendedor; }
    public String getSerieCorrelativo() { return serieCorrelativo; }
    public String getNombreDestinatario() { return nombreDestinatario; }
    public String getCorreoDestinatario() { return correoDestinatario; }
    public BigDecimal getTotal() { return total; }
    public LocalDateTime getFechaEmision() { return fechaEmision; }
}
