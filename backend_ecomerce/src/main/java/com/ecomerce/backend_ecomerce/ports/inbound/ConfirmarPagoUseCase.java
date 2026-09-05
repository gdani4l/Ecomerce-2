package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ConfirmarPagoRequestDto;

public interface ConfirmarPagoUseCase {
    boolean confirmar(ConfirmarPagoRequestDto request);
}