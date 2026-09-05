package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.domain.models.Pedido;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ConfirmarPagoRequestDto;
import com.ecomerce.backend_ecomerce.infrastructure.config.AccesoDenegadoException;
import com.ecomerce.backend_ecomerce.infrastructure.config.SesionHttp;
import com.ecomerce.backend_ecomerce.ports.inbound.ConfirmarPagoUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.PedidoRepositoryPort;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pagos")
@CrossOrigin(origins = "http://localhost:4200")
public class PagoController {

    private final ConfirmarPagoUseCase confirmarPagoUseCase;
    private final PedidoRepositoryPort pedidoRepositoryPort;

    public PagoController(ConfirmarPagoUseCase confirmarPagoUseCase,
            PedidoRepositoryPort pedidoRepositoryPort) {
        this.confirmarPagoUseCase = confirmarPagoUseCase;
        this.pedidoRepositoryPort = pedidoRepositoryPort;
    }

    @PostMapping("/confirmar")
    public ResponseEntity<String> confirmarPago(@RequestBody ConfirmarPagoRequestDto request,
            HttpServletRequest httpRequest) {
        Pedido pedido = pedidoRepositoryPort.obtenerPedidoPorId(request.getIdPedido())
                .orElseThrow(() -> new IllegalArgumentException("Pedido no encontrado"));
        Integer idUsuarioPedido = pedidoRepositoryPort.obtenerIdUsuarioPorComprador(pedido.getIdComprador());
        Integer idUsuarioSesion = SesionHttp.idUsuario(httpRequest);
        if (idUsuarioPedido == null || !idUsuarioPedido.equals(idUsuarioSesion)) {
            throw new AccesoDenegadoException();
        }
        boolean exitoso = confirmarPagoUseCase.confirmar(request);
        if (exitoso) {
            return ResponseEntity.ok("Pago procesado y aprobado correctamente");
        } else {
            return ResponseEntity.badRequest().body("El pago fue rechazado por la pasarela");
        }
    }
}