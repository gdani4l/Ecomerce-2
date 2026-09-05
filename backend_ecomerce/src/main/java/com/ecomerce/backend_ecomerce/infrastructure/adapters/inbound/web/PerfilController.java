package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.PerfilUsuarioDto;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerPerfilUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ModificarPerfilUseCase;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/perfil")
@CrossOrigin(origins = "http://localhost:4200")
public class PerfilController {

    private final ObtenerPerfilUseCase obtenerPerfilUseCase;
    private final ModificarPerfilUseCase modificarPerfilUseCase;

    public PerfilController(ObtenerPerfilUseCase obtenerPerfilUseCase, ModificarPerfilUseCase modificarPerfilUseCase) {
        this.obtenerPerfilUseCase = obtenerPerfilUseCase;
        this.modificarPerfilUseCase = modificarPerfilUseCase;
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<PerfilUsuarioDto> obtenerPerfil(@PathVariable Integer idUsuario,
            HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        return ResponseEntity.ok(obtenerPerfilUseCase.ejecutar(idUsuario));
    }

    @PutMapping("/actualizar")
    public ResponseEntity<Void> actualizarPerfil(@RequestBody PerfilUsuarioDto dto, HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, dto.getIdUsuario());
        modificarPerfilUseCase.ejecutar(dto);
        return ResponseEntity.ok().build();
    }
}