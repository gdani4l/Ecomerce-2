package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.application.services.RecuperacionPasswordService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/recuperacion")
@CrossOrigin(origins = "http://localhost:4200")
public class RecuperacionPasswordController {

    private final RecuperacionPasswordService recuperacionService;

    public RecuperacionPasswordController(RecuperacionPasswordService recuperacionService) {
        this.recuperacionService = recuperacionService;
    }

    @PostMapping("/solicitar")
    public ResponseEntity<?> solicitar(@RequestBody Map<String, String> body) {
        try {
            recuperacionService.solicitarRecuperacion(body.get("correo"));
            return ResponseEntity.ok(mensaje("Si el correo está registrado, recibirás un enlace para restablecer tu contraseña."));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(error(e.getMessage()));
        }
    }

    @GetMapping("/validar")
    public ResponseEntity<?> validar(@RequestParam String token) {
        try {
            recuperacionService.validarToken(token);
            return ResponseEntity.ok(mensaje("Token válido"));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(error(e.getMessage()));
        }
    }

    @PostMapping("/resetear")
    public ResponseEntity<?> resetear(@RequestBody Map<String, String> body) {
        try {
            recuperacionService.resetearPassword(body.get("token"), body.get("nuevaPassword"));
            return ResponseEntity.ok(mensaje("Tu contraseña fue actualizada correctamente."));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(error(e.getMessage()));
        }
    }

    private Map<String, String> mensaje(String m) {
        Map<String, String> r = new HashMap<>();
        r.put("mensaje", m);
        return r;
    }

    private Map<String, String> error(String m) {
        Map<String, String> r = new HashMap<>();
        r.put("error", m);
        return r;
    }
}
