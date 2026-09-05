package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "vendedor")
public class VendedorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_vendedor")
    private Integer idVendedor;

    @Column(name = "id_usuario", nullable = false, unique = true)
    private Integer idUsuario;

    @Column(name = "nombre_tienda", nullable = false, length = 120)
    private String nombreTienda;

    @Column(name = "reputacion", precision = 3, scale = 2)
    private BigDecimal reputacion;

    public VendedorEntity() {
    }

    public VendedorEntity(Integer idVendedor, Integer idUsuario, String nombreTienda, BigDecimal reputacion) {
        this.idVendedor = idVendedor;
        this.idUsuario = idUsuario;
        this.nombreTienda = nombreTienda;
        this.reputacion = reputacion;
    }

    public Integer getIdVendedor() {
        return idVendedor;
    }

    public void setIdVendedor(Integer idVendedor) {
        this.idVendedor = idVendedor;
    }

    public Integer getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Integer idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreTienda() {
        return nombreTienda;
    }

    public void setNombreTienda(String nombreTienda) {
        this.nombreTienda = nombreTienda;
    }

    public BigDecimal getReputacion() {
        return reputacion;
    }

    public void setReputacion(BigDecimal reputacion) {
        this.reputacion = reputacion;
    }
}