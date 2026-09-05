package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.application.services.CategoriaService;
import com.ecomerce.backend_ecomerce.domain.models.Categoria;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.CategoriaDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/categorias")
@CrossOrigin(origins = "http://localhost:4200")
public class CategoriaAdminController {
    private static final Logger log = LoggerFactory.getLogger(CategoriaAdminController.class);
    private final CategoriaService categoriaService;

    public CategoriaAdminController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> listarTodas() {
        log.info("Listando todas las categorías");
        return ResponseEntity.ok(categoriaService.obtenerTodas());
    }

    @PostMapping
    public ResponseEntity<?> crearCategoria(@RequestBody CategoriaDto dto) {
        log.info("Recibida solicitud para crear categoría: {}", dto.getNombre());
        try {
            Categoria nueva = categoriaService.crearCategoria(dto.getNombre(), dto.getDescripcion());
            log.info("Categoría creada exitosamente: {}", nueva.getNombre());
            return ResponseEntity.status(HttpStatus.CREATED).body(nueva);
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al crear categoría: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("Error interno al crear categoría: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error interno del servidor: " + e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarCategoria(
            @PathVariable Integer id,
            @RequestBody CategoriaDto dto) {
        log.info("Recibida solicitud para actualizar categoría ID: {}, Nombre: {}", id, dto.getNombre());
        try {
            Categoria actualizada = categoriaService.actualizarCategoria(id, dto.getNombre(), dto.getDescripcion());
            log.info("Categoría actualizada exitosamente: {}", actualizada.getNombre());
            return ResponseEntity.ok(actualizada);
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al actualizar categoría: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("Error interno al actualizar categoría: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error interno del servidor: " + e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCategoria(@PathVariable Integer id) {
        log.info("Recibida solicitud para eliminar categoría ID: {}", id);
        try {
            categoriaService.eliminarCategoria(id);
            log.info("Categoría eliminada exitosamente ID: {}", id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.error("Error de validación al eliminar categoría: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        } catch (IllegalStateException e) {
            log.warn("Intento de eliminar categoría con productos asociados: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            log.error("Error interno al eliminar categoría: ", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("error", "Error interno del servidor: " + e.getMessage()));
        }
    }
}