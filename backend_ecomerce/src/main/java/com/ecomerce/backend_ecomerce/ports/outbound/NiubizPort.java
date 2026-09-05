package com.ecomerce.backend_ecomerce.ports.outbound;

import java.math.BigDecimal;
import java.util.Map;

public interface NiubizPort {
    String obtenerTokenSeguridad();

    String crearSesionCobro(String tokenSeguridad, BigDecimal montoTotal);

    Map<String, Object> autorizarTransaccion(String tokenSeguridad, String transactionToken, BigDecimal monto,
            String purchaseNumber);
}