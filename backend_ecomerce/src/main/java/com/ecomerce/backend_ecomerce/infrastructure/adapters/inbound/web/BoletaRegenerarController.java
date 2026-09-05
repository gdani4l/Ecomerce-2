package com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web;

import com.ecomerce.backend_ecomerce.application.services.boleta.BoletaService;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.BoletaJpaRepository;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.PedidoEntity;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.PedidoJpaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/boletas-admin")
@CrossOrigin(origins = "http://localhost:4200")
public class BoletaRegenerarController {

    private final BoletaService boletaService;
    private final PedidoJpaRepository pedidoJpaRepository;
    private final BoletaJpaRepository boletaJpaRepository;

    public BoletaRegenerarController(BoletaService boletaService,
                                     PedidoJpaRepository pedidoJpaRepository,
                                     BoletaJpaRepository boletaJpaRepository) {
        this.boletaService = boletaService;
        this.pedidoJpaRepository = pedidoJpaRepository;
        this.boletaJpaRepository = boletaJpaRepository;
    }

    @PostMapping("/regenerar-faltantes")
    public ResponseEntity<Map<String, Object>> regenerarFaltantes() {
        int generadas = 0;
        int yaTenian = 0;

        for (PedidoEntity pedido : pedidoJpaRepository.findByEstado("PAGADO")) {
            boolean tieneBoleta = !boletaJpaRepository.findByIdPedido(pedido.getIdPedido()).isEmpty();
            if (tieneBoleta) {
                yaTenian++;
                continue;
            }
            try {
                boletaService.emitirBoletas(pedido.getIdPedido(), false);
                generadas++;
            } catch (Exception e) {
                System.err.println("No se pudo generar boleta del pedido "
                        + pedido.getIdPedido() + ": " + e.getMessage());
            }
        }

        Map<String, Object> res = new HashMap<>();
        res.put("boletasGeneradas", generadas);
        res.put("pedidosQueYaTenian", yaTenian);
        res.put("mensaje", "Proceso completado. Las boletas se crearon sin enviar correos.");
        return ResponseEntity.ok(res);
    }
}
