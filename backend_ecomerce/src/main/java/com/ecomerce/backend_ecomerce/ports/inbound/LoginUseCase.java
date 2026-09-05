package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.domain.models.Usuario;

public interface LoginUseCase {
    Usuario login(String correo, String contrasena);
}