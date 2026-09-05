package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto;

import java.math.BigDecimal;

public class CheckoutResponseDto {
    private String sessionToken;
    private String merchantId;
    private Integer idPedido;
    private BigDecimal subtotal;
    private BigDecimal igv;
    private BigDecimal total;

    public CheckoutResponseDto(String sessionToken, String merchantId, Integer idPedido, BigDecimal subtotal,
            BigDecimal igv, BigDecimal total) {
        this.sessionToken = sessionToken;
        this.merchantId = merchantId;
        this.idPedido = idPedido;
        this.subtotal = subtotal;
        this.igv = igv;
        this.total = total;
    }

    public String getSessionToken() {
        return sessionToken;
    }

    public void setSessionToken(String sessionToken) {
        this.sessionToken = sessionToken;
    }

    public String getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(String merchantId) {
        this.merchantId = merchantId;
    }

    public Integer getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(Integer idPedido) {
        this.idPedido = idPedido;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(BigDecimal subtotal) {
        this.subtotal = subtotal;
    }

    public BigDecimal getIgv() {
        return igv;
    }

    public void setIgv(BigDecimal igv) {
        this.igv = igv;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}