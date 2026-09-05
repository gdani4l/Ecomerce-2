package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.CheckoutResponseDto;

public interface ProcesarCheckoutUseCase {
    CheckoutResponseDto iniciarCheckout(Integer idUsuario);
}