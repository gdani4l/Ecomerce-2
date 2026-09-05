package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.CompraDto;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import com.ecomerce.backend_ecomerce.ports.outbound.MisComprasPort;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/compras")
@CrossOrigin(origins = "http://localhost:4200")
public class MisComprasController {

    private final MisComprasPort misComprasPort;

    public MisComprasController(MisComprasPort misComprasPort) {
        this.misComprasPort = misComprasPort;
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<CompraDto>> misCompras(@PathVariable Integer idUsuario, HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        return ResponseEntity.ok(misComprasPort.obtenerComprasPorUsuario(idUsuario));
    }
}
