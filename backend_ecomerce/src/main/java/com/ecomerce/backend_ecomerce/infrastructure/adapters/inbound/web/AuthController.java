package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.application.services.AuthService;
import com.ecomerce.backend_ecomerce.domain.models.Comprador;
import com.ecomerce.backend_ecomerce.domain.models.Usuario;
import com.ecomerce.backend_ecomerce.infrastructure.config.JwtService;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:4200")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        try {
            String correo = credenciales.get("correo");
            String contrasena = credenciales.get("contrasena");
            Usuario usuario = authService.login(correo, contrasena);
            String token = jwtService.generarToken(usuario.getIdUsuario(), usuario.getCorreo(), usuario.getRoles());
            return ResponseEntity.ok(Map.of("token", token, "usuario", usuario));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/registro-comprador")
    public ResponseEntity<?> registrarComprador(@RequestBody Usuario usuario) {
        try {
            Comprador nuevoComprador = authService.registrarComprador(usuario);
            return new ResponseEntity<>(nuevoComprador, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(HttpServletRequest request) {
        Integer idUsuario = SesionHttp.idUsuario(request);
        if (idUsuario == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "No autenticado."));
        }
        try {
            Usuario usuario = authService.obtenerConRoles(idUsuario);
            String token = jwtService.generarToken(usuario.getIdUsuario(), usuario.getCorreo(), usuario.getRoles());
            return ResponseEntity.ok(Map.of("token", token, "usuario", usuario));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/estado/{idUsuario}")
    public ResponseEntity<?> estado(@PathVariable Integer idUsuario, HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        String estado = authService.obtenerEstado(idUsuario);
        boolean activo = estado != null && estado.equalsIgnoreCase("ACTIVO");
        return ResponseEntity.ok(Map.of(
                "idUsuario", idUsuario,
                "estado", estado != null ? estado : "DESCONOCIDO",
                "activo", activo));
    }
}