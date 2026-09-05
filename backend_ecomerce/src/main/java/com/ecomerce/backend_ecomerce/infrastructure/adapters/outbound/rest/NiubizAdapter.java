package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.rest;

import com.ecomerce.backend_ecomerce.ports.outbound.NiubizPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

@Component
public class NiubizAdapter implements NiubizPort {

    private final RestTemplate restTemplate;

    @Value("${niubiz.api.url.security}")
    private String securityUrl;

    @Value("${niubiz.api.user}")
    private String apiUser;

    @Value("${niubiz.api.password}")
    private String apiPassword;

    @Value("${niubiz.api.url.session}")
    private String sessionUrl;

    @Value("${niubiz.merchant-id}")
    private String merchantId;

    @Value("${niubiz.api.url.authorization}")
    private String authorizationUrl;

    public NiubizAdapter(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Override
    public String obtenerTokenSeguridad() {
        HttpHeaders headers = new HttpHeaders();
        String auth = apiUser + ":" + apiPassword;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());
        headers.set("Authorization", "Basic " + encodedAuth);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                securityUrl,
                HttpMethod.GET,
                entity,
                String.class);

        return response.getBody();
    }

    @Override
    public String crearSesionCobro(String tokenSeguridad, BigDecimal montoTotal) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", tokenSeguridad);

        Map<String, Object> body = new HashMap<>();
        body.put("channel", "web");
        body.put("amount", montoTotal);

        Map<String, Object> antifraud = new HashMap<>();
        antifraud.put("clientIp", "127.0.0.1");

        Map<String, String> merchantDefineData = new HashMap<>();
        merchantDefineData.put("MDD4", "cliente@prueba.com");
        merchantDefineData.put("MDD21", "0");
        merchantDefineData.put("MDD32", "00000000");
        merchantDefineData.put("MDD75", "Registrado");
        merchantDefineData.put("MDD77", "1");

        antifraud.put("merchantDefineData", merchantDefineData);
        body.put("antifraud", antifraud);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);

        String url = sessionUrl + merchantId;

        ResponseEntity<Map> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                Map.class);

        return (String) response.getBody().get("sessionToken");
    }

    @Override
    public Map<String, Object> autorizarTransaccion(String tokenSeguridad, String transactionToken, BigDecimal monto,
            String purchaseNumber) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", tokenSeguridad);

        Map<String, Object> order = new HashMap<>();
        order.put("tokenId", transactionToken);
        order.put("purchaseNumber", purchaseNumber);
        order.put("amount", monto);
        order.put("currency", "PEN");

        Map<String, Object> body = new HashMap<>();
        body.put("channel", "web");
        body.put("captureType", "manual");
        body.put("countable", true);
        body.put("order", order);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        String url = authorizationUrl + merchantId;

        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                    url,
                    HttpMethod.POST,
                    entity,
                    Map.class);
            return response.getBody();
        } catch (Exception e) {
            throw new RuntimeException("Error al autorizar la transacción con Niubiz: " + e.getMessage());
        }
    }
}