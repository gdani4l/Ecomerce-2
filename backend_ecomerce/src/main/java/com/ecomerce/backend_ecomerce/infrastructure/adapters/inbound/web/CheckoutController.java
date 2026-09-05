package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.CheckoutResponseDto;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import com.ecomerce.backend_ecomerce.ports.inbound.ProcesarCheckoutUseCase;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/checkout")
@CrossOrigin(origins = "http://localhost:4200")
public class CheckoutController {

    private final ProcesarCheckoutUseCase procesarCheckoutUseCase;

    public CheckoutController(ProcesarCheckoutUseCase procesarCheckoutUseCase) {
        this.procesarCheckoutUseCase = procesarCheckoutUseCase;
    }

    @PostMapping("/iniciar/{idUsuario}")
    public ResponseEntity<?> iniciarPago(@PathVariable Integer idUsuario, HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        try {
            CheckoutResponseDto response = procesarCheckoutUseCase.iniciarCheckout(idUsuario);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            e.printStackTrace(); 
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }
}