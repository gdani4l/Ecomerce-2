package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/consulta")
@CrossOrigin(origins = "http://localhost:4200")
public class ConsultaRucController {

    @Value("${apiperu.token}")
    private String apiPeruToken;

    @PostMapping("/ruc")
    public ResponseEntity<?> consultarRuc(@RequestBody Map<String, String> body) {
        String ruc = body != null ? body.get("ruc") : null;
        if (ruc == null || !ruc.matches("\\d{11}")) {
            return ResponseEntity.badRequest().body(error("El RUC debe tener exactamente 11 dígitos numéricos"));
        }

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Accept", "application/json");
        headers.set("Authorization", "Bearer " + apiPeruToken);

        Map<String, String> payload = new HashMap<>();
        payload.put("ruc", ruc);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(payload, headers);
        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<Map> respuesta = restTemplate.postForEntity(
                    "https://apiperu.dev/api/ruc", request, Map.class);

            Map<String, Object> cuerpo = respuesta.getBody();
            if (cuerpo == null || !Boolean.TRUE.equals(cuerpo.get("success"))) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(error("No se encontró información para el RUC consultado"));
            }
            return ResponseEntity.ok(cuerpo);
        } catch (HttpClientErrorException.NotFound nf) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(error("RUC no encontrado en SUNAT"));
        } catch (HttpClientErrorException.Unauthorized ua) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(error("Token de consulta inválido o caducado"));
        } catch (RestClientException e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body(error("No se pudo conectar con el servicio de consulta RUC"));
        }
    }

    private Map<String, String> error(String mensaje) {
        Map<String, String> e = new HashMap<>();
        e.put("error", mensaje);
        return e;
    }
}
