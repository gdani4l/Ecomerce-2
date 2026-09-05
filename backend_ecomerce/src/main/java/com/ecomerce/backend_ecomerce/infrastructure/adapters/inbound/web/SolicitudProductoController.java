package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.domain.models.SolicitudProducto;
import com.ecomerce.backend_ecomerce.infrastructure.config.AccesoDenegadoException;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import com.ecomerce.backend_ecomerce.ports.inbound.RegistrarSolicitudUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ModeracionSolicitudUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorRepositoryPort;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/solicitudes")
@CrossOrigin(origins = "http://localhost:4200")
public class SolicitudProductoController {

    private final RegistrarSolicitudUseCase useCase;
    private final ModeracionSolicitudUseCase moderacionUseCase;
    private final VendedorRepositoryPort vendedorRepositoryPort;

    public SolicitudProductoController(RegistrarSolicitudUseCase useCase,
            ModeracionSolicitudUseCase moderacionUseCase,
            VendedorRepositoryPort vendedorRepositoryPort) {
        this.useCase = useCase;
        this.moderacionUseCase = moderacionUseCase;
        this.vendedorRepositoryPort = vendedorRepositoryPort;
    }

    @PostMapping(value = "/registrar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> registrarSolicitud(
            @RequestParam("idVendedor") Integer idVendedor,
            @RequestParam("idCategoria") Integer idCategoria,
            @RequestParam("nombre") String nombre,
            @RequestParam("descripcion") String descripcion,
            @RequestParam("precio") BigDecimal precio,
            @RequestParam("stock") Integer stock,
            @RequestParam("fotos") List<MultipartFile> fotos,
            HttpServletRequest request) {
        Integer idUsuario = SesionHttp.idUsuario(request);
        boolean esPropietario = idUsuario != null && vendedorRepositoryPort.buscarPorUsuarioId(idUsuario)
                .map(v -> v.getIdVendedor().equals(idVendedor))
                .orElse(false);
        if (!esPropietario) {
            throw new AccesoDenegadoException();
        }
        try {
            SolicitudProducto solicitud = new SolicitudProducto();
            solicitud.setIdVendedor(idVendedor);
            solicitud.setIdCategory(idCategoria);
            solicitud.setNombre(nombre);
            solicitud.setDescripcion(descripcion);
            solicitud.setPrecio(precio);
            solicitud.setStock(stock);

            SolicitudProducto resultado = useCase.ejecutar(solicitud, fotos);
            return ResponseEntity.status(HttpStatus.CREATED).body(resultado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/pendientes")
    public ResponseEntity<List<SolicitudProducto>> obtenerPendientes() {
        return ResponseEntity.ok(moderacionUseCase.listarPendientes());
    }

    @GetMapping("/historial")
    public ResponseEntity<List<SolicitudProducto>> obtenerHistorial() {
        return ResponseEntity.ok(moderacionUseCase.listarHistorial());
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> cambiarEstado(@PathVariable Integer id, @RequestBody Map<String, String> body) {
        try {
            String nuevoEstado = body.get("estado");
            SolicitudProducto resultado = moderacionUseCase.procesar(id, nuevoEstado);
            return ResponseEntity.ok(resultado);
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("error", e.getMessage()));
        }
    }
}