package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.domain.models.DetalleCarrito;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import com.ecomerce.backend_ecomerce.ports.inbound.GestionarCarritoUseCase;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/carrito")
@CrossOrigin(origins = "http://localhost:4200")
public class CarritoController {

    private final GestionarCarritoUseCase gestionarCarritoUseCase;

    public CarritoController(GestionarCarritoUseCase gestionarCarritoUseCase) {
        this.gestionarCarritoUseCase = gestionarCarritoUseCase;
    }

    @GetMapping("/comprador/{idUsuario}")
    public ResponseEntity<List<DetalleCarrito>> obtenerCarrito(@PathVariable Integer idUsuario,
            HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        return ResponseEntity.ok(gestionarCarritoUseCase.obtenerCarrito(idUsuario));
    }

    @PostMapping("/comprador/{idUsuario}/agregar")
    public ResponseEntity<List<DetalleCarrito>> agregarProducto(
            @PathVariable Integer idUsuario,
            @RequestParam Integer idProducto,
            @RequestParam Integer cantidad,
            HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        return ResponseEntity.ok(gestionarCarritoUseCase.agregarProducto(idUsuario, idProducto, cantidad));
    }

    @PutMapping("/comprador/{idUsuario}/actualizar")
    public ResponseEntity<List<DetalleCarrito>> actualizarCantidad(
            @PathVariable Integer idUsuario,
            @RequestParam Integer idProducto,
            @RequestParam Integer cantidad,
            HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        return ResponseEntity.ok(gestionarCarritoUseCase.actualizarCantidad(idUsuario, idProducto, cantidad));
    }

    @DeleteMapping("/comprador/{idUsuario}/eliminar/{idProducto}")
    public ResponseEntity<List<DetalleCarrito>> eliminarProducto(
            @PathVariable Integer idUsuario,
            @PathVariable Integer idProducto,
            HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        return ResponseEntity.ok(gestionarCarritoUseCase.eliminarProducto(idUsuario, idProducto));
    }

    @DeleteMapping("/comprador/{idUsuario}/limpiar")
    public ResponseEntity<Void> limpiarCarrito(@PathVariable Integer idUsuario, HttpServletRequest request) {
        SesionHttp.exigirPropietario(request, idUsuario);
        gestionarCarritoUseCase.limpiarCarrito(idUsuario);
        return ResponseEntity.noContent().build();
    }
}