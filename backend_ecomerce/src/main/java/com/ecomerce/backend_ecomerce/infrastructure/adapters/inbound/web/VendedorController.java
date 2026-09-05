package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.domain.models.Vendedor;
import com.ecomerce.backend_ecomerce.domain.models.Documento;
import com.ecomerce.backend_ecomerce.ports.inbound.RegistrarVendedorUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorRepositoryPort;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.RegistroVendedorDto;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/vendedores")
@CrossOrigin(origins = "http://localhost:4200")
public class VendedorController {

    private final RegistrarVendedorUseCase registrarVendedorUseCase;
    private final VendedorRepositoryPort vendedorRepositoryPort;

    public VendedorController(RegistrarVendedorUseCase registrarVendedorUseCase,
            VendedorRepositoryPort vendedorRepositoryPort) {
        this.registrarVendedorUseCase = registrarVendedorUseCase;
        this.vendedorRepositoryPort = vendedorRepositoryPort;
    }

    @GetMapping("/existe-tienda")
    public ResponseEntity<Map<String, Boolean>> verificarNombreTienda(@RequestParam String nombre) {
        boolean existe = vendedorRepositoryPort.findAll().stream()
                .anyMatch(v -> v.getNombreTienda().equalsIgnoreCase(nombre.trim()));
        return ResponseEntity.ok(Map.of("existe", existe));
    }

    @PostMapping("/registrar")
    public ResponseEntity<?> registrarVendedor(@RequestBody RegistroVendedorDto dto, HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, dto.getIdUsuario());
        try {
            if (dto.getNombreTienda() == null || dto.getNombreTienda().trim().isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("El nombre de la tienda es obligatorio.");
            }

            boolean existe = vendedorRepositoryPort.findAll().stream()
                    .anyMatch(v -> v.getNombreTienda().equalsIgnoreCase(dto.getNombreTienda().trim()));
            if (existe) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("El nombre de la tienda ya se encuentra en uso.");
            }

            Documento documento = new Documento();
            documento.setIdUsuario(dto.getIdUsuario());
            documento.setTipoDocumento(dto.getTipoDocumento());
            documento.setNumeroDocumento(dto.getNumeroDocumento());

            Vendedor nuevoVendedor = registrarVendedorUseCase.registrarComoVendedor(
                    dto.getIdUsuario(),
                    dto.getNombreTienda(),
                    documento,
                    dto.getDepartamento(),
                    dto.getProvincia(),
                    dto.getDistrito());

            return new ResponseEntity<>(nuevoVendedor, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<?> obtenerPorUsuarioId(@PathVariable Integer idUsuario, HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        return vendedorRepositoryPort.buscarPorUsuarioId(idUsuario)
                .map(vendedor -> ResponseEntity.ok(vendedor))
                .orElse(ResponseEntity.notFound().build());
    }
}
