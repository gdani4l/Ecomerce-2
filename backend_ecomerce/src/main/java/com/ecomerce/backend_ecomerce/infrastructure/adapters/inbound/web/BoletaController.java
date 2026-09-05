package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.BoletaResumenDto;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.BoletaEntity;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.BoletaJpaRepository;
import com.ecomerce.backend_ecomerce.infrastructure.config.AccesoDenegadoException;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorRepositoryPort;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/boletas")
@CrossOrigin(origins = "http://localhost:4200")
public class BoletaController {

    private final BoletaJpaRepository boletaJpaRepository;
    private final VendedorRepositoryPort vendedorRepositoryPort;

    public BoletaController(BoletaJpaRepository boletaJpaRepository,
            VendedorRepositoryPort vendedorRepositoryPort) {
        this.boletaJpaRepository = boletaJpaRepository;
        this.vendedorRepositoryPort = vendedorRepositoryPort;
    }

    private boolean esVendedorPropietario(HttpServletRequest request, Integer idVendedor) {
        Integer idUsuario = SesionHttp.idUsuario(request);
        return idUsuario != null && idVendedor != null && vendedorRepositoryPort.buscarPorUsuarioId(idUsuario)
                .map(v -> v.getIdVendedor().equals(idVendedor))
                .orElse(false);
    }

    private void exigirAccesoBoleta(HttpServletRequest request, BoletaEntity boleta) {
        if (SesionHttp.tieneRol(request, "ADMIN")) {
            return;
        }
        String correo = SesionHttp.correo(request);
        boolean esDestinatario = correo != null && correo.equalsIgnoreCase(boleta.getCorreoDestinatario());
        if (esDestinatario || esVendedorPropietario(request, boleta.getIdVendedor())) {
            return;
        }
        throw new AccesoDenegadoException();
    }

    @GetMapping("/admin")
    public ResponseEntity<List<BoletaResumenDto>> listarParaAdmin() {
        List<BoletaResumenDto> lista = boletaJpaRepository.findByTipo("COMPRADOR").stream()
                .map(this::aResumen)
                .sorted((a, b) -> b.getFechaEmision().compareTo(a.getFechaEmision()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/vendedor/{idVendedor}")
    public ResponseEntity<List<BoletaResumenDto>> listarParaVendedor(@PathVariable Integer idVendedor,
            HttpServletRequest request) {
        if (!esVendedorPropietario(request, idVendedor) && !SesionHttp.tieneRol(request, "ADMIN")) {
            throw new AccesoDenegadoException();
        }
        List<BoletaResumenDto> lista = boletaJpaRepository.findByIdVendedorAndTipo(idVendedor, "VENDEDOR").stream()
                .map(this::aResumen)
                .sorted((a, b) -> b.getFechaEmision().compareTo(a.getFechaEmision()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/{idBoleta}/descargar")
    public ResponseEntity<byte[]> descargar(@PathVariable Integer idBoleta, HttpServletRequest request) {
        BoletaEntity boleta = boletaJpaRepository.findById(idBoleta).orElse(null);
        if (boleta == null || boleta.getArchivoPdf() == null) {
            return ResponseEntity.notFound().build();
        }
        exigirAccesoBoleta(request, boleta);
        return construirRespuestaPdf(boleta);
    }

    @GetMapping("/pedido/{idPedido}/comprador")
    public ResponseEntity<byte[]> descargarBoletaComprador(@PathVariable Integer idPedido,
            HttpServletRequest request) {
        BoletaEntity boleta = boletaJpaRepository.findByIdPedido(idPedido).stream()
                .filter(b -> "COMPRADOR".equalsIgnoreCase(b.getTipo()))
                .findFirst()
                .orElse(null);
        if (boleta == null || boleta.getArchivoPdf() == null) {
            return ResponseEntity.notFound().build();
        }
        exigirAccesoBoleta(request, boleta);
        return construirRespuestaPdf(boleta);
    }

    private ResponseEntity<byte[]> construirRespuestaPdf(BoletaEntity boleta) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "Boleta-" + boleta.getSerieCorrelativo() + ".pdf");
        return ResponseEntity.ok().headers(headers).body(boleta.getArchivoPdf());
    }

    private BoletaResumenDto aResumen(BoletaEntity b) {
        return new BoletaResumenDto(
                b.getIdBoleta(), b.getIdPedido(), b.getTipo(), b.getIdVendedor(),
                b.getSerieCorrelativo(), b.getNombreDestinatario(), b.getCorreoDestinatario(),
                b.getTotal(), b.getFechaEmision());
    }
}
