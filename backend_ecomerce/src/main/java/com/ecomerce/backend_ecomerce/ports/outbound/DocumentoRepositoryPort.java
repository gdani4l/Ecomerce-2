package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.Documento;

public interface DocumentoRepositoryPort {
    Documento guardar(Documento documento);
}