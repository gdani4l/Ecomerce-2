package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.CompraDto;
import java.util.List;

public interface MisComprasPort {
    List<CompraDto> obtenerComprasPorUsuario(Integer idUsuario);
}
