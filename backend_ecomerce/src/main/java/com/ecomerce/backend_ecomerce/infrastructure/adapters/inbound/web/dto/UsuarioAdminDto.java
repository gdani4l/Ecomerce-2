package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

public class UsuarioAdminDto {
    private Integer idUsuario;
    private String nombreCompleto;
    private String correo;
    private String estado;
    private boolean esVendedor;

    public UsuarioAdminDto(Integer idUsuario, String nombreCompleto, String correo, String estado, boolean esVendedor) {
        this.idUsuario = idUsuario;
        this.nombreCompleto = nombreCompleto;
        this.correo = correo;
        this.estado = estado;
        this.esVendedor = esVendedor;
    }

    public Integer getIdUsuario() { return idUsuario; }
    public void setIdUsuario(Integer idUsuario) { this.idUsuario = idUsuario; }

    public String getNombreCompleto() { return nombreCompleto; }
    public void setNombreCompleto(String nombreCompleto) { this.nombreCompleto = nombreCompleto; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public boolean isEsVendedor() { return esVendedor; }
    public void setEsVendedor(boolean esVendedor) { this.esVendedor = esVendedor; }
}
