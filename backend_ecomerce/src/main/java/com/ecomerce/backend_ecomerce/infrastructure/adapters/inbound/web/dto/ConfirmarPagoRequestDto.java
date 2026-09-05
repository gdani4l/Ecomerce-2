package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

public class ConfirmarPagoRequestDto {
    private String transactionToken;
    private Integer idPedido;
    private String metodoPago;

    public String getTransactionToken() { return transactionToken; }
    public void setTransactionToken(String transactionToken) { this.transactionToken = transactionToken; }

    public Integer getIdPedido() { return idPedido; }
    public void setIdPedido(Integer idPedido) { this.idPedido = idPedido; }

    public String getMetodoPago() { return metodoPago; }
    public void setMetodoPago(String metodoPago) { this.metodoPago = metodoPago; }
}
