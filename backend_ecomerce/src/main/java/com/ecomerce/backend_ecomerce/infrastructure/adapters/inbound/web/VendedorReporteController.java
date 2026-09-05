package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.GananciaPeriodoDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.ProductoVendedorTopDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.ResumenVendedorDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.VendedorReporteDtos.VentaHistorialDto;
import com.ecomerce.backend_ecomerce.infrastructure.config.AccesoDenegadoException;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorReportePort;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorRepositoryPort;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/vendedor-reportes")
@CrossOrigin(origins = "http://localhost:4200")
public class VendedorReporteController {

    private final VendedorReportePort vendedorReportePort;
    private final VendedorRepositoryPort vendedorRepositoryPort;

    public VendedorReporteController(VendedorReportePort vendedorReportePort,
            VendedorRepositoryPort vendedorRepositoryPort) {
        this.vendedorReportePort = vendedorReportePort;
        this.vendedorRepositoryPort = vendedorRepositoryPort;
    }

    private void exigirVendedorPropietario(HttpServletRequest request, Integer idVendedor) {
        Integer idUsuario = SesionHttp.idUsuario(request);
        boolean esPropietario = idUsuario != null && vendedorRepositoryPort.buscarPorUsuarioId(idUsuario)
                .map(v -> v.getIdVendedor().equals(idVendedor))
                .orElse(false);
        if (!esPropietario && !SesionHttp.tieneRol(request, "ADMIN")) {
            throw new AccesoDenegadoException();
        }
    }

    @GetMapping("/{idVendedor}/resumen")
    public ResponseEntity<ResumenVendedorDto> resumen(
            @PathVariable Integer idVendedor,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            HttpServletRequest request) {
        exigirVendedorPropietario(request, idVendedor);
        return ResponseEntity.ok(vendedorReportePort.obtenerResumen(idVendedor, desde, hasta));
    }

    @GetMapping("/{idVendedor}/historial")
    public ResponseEntity<List<VentaHistorialDto>> historial(@PathVariable Integer idVendedor,
            HttpServletRequest request) {
        exigirVendedorPropietario(request, idVendedor);
        return ResponseEntity.ok(vendedorReportePort.obtenerHistorialVentas(idVendedor));
    }

    @GetMapping("/{idVendedor}/productos-top")
    public ResponseEntity<List<ProductoVendedorTopDto>> productosTop(
            @PathVariable Integer idVendedor,
            @RequestParam(defaultValue = "10") int limite,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
            HttpServletRequest request) {
        exigirVendedorPropietario(request, idVendedor);
        return ResponseEntity.ok(vendedorReportePort.obtenerProductosTop(idVendedor, limite, desde, hasta));
    }

    @GetMapping("/{idVendedor}/ganancias")
    public ResponseEntity<GananciaPeriodoDto> ganancias(
            @PathVariable Integer idVendedor,
            @RequestParam(defaultValue = "mes") String periodo,
            HttpServletRequest request) {
        exigirVendedorPropietario(request, idVendedor);
        return ResponseEntity.ok(vendedorReportePort.obtenerGanancias(idVendedor, periodo));
    }
}
