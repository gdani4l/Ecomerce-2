package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.application.services.AdminService;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.GananciasDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoAdminDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoTopDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.UsuarioAdminDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VentaVendedorDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "http://localhost:4200")
public class AdminController {

    private final AdminService adminService;

    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @GetMapping("/ventas-por-vendedor")
    public ResponseEntity<List<VentaVendedorDto>> ventasPorVendedor() {
        return ResponseEntity.ok(adminService.obtenerVentasPorVendedor());
    }

    @GetMapping("/usuarios")
    public ResponseEntity<List<UsuarioAdminDto>> listarUsuarios() {
        return ResponseEntity.ok(adminService.listarUsuarios());
    }

    @PutMapping("/usuarios/{idUsuario}/estado")
    public ResponseEntity<?> cambiarEstadoUsuario(
            @PathVariable Integer idUsuario,
            @RequestBody Map<String, String> body) {
        adminService.cambiarEstadoUsuario(idUsuario, body.get("estado"));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductoAdminDto>> listarProductos() {
        return ResponseEntity.ok(adminService.listarProductosConTienda());
    }

    @PutMapping("/productos/{idProducto}/estado")
    public ResponseEntity<?> cambiarEstadoProducto(
            @PathVariable Integer idProducto,
            @RequestBody Map<String, String> body) {
        adminService.cambiarEstadoProducto(idProducto, body.get("estado"));
        return ResponseEntity.ok().build();
    }

    @GetMapping("/ganancias")
    public ResponseEntity<GananciasDto> ganancias(
            @RequestParam(defaultValue = "dia") String periodo) {
        return ResponseEntity.ok(adminService.obtenerGanancias(periodo));
    }

    @GetMapping("/productos-top")
    public ResponseEntity<List<ProductoTopDto>> productosTop(
            @RequestParam(defaultValue = "10") int limite) {
        return ResponseEntity.ok(adminService.obtenerProductosMasVendidos(limite));
    }

    @GetMapping("/solicitudes-pendientes/count")
    public ResponseEntity<Map<String, Long>> contarSolicitudesPendientes() {
        return ResponseEntity.ok(Map.of("pendientes", adminService.contarSolicitudesPendientes()));
    }
}
