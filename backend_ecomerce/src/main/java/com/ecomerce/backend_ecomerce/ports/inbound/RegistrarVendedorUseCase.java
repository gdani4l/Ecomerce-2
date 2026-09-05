package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.domain.models.Vendedor;
import com.ecomerce.backend_ecomerce.domain.models.Documento;

public interface RegistrarVendedorUseCase {
    Vendedor registrarComoVendedor(Integer idUsuario, String nombreTienda, Documento documento,
                                   String departamento, String provincia, String distrito);
}
