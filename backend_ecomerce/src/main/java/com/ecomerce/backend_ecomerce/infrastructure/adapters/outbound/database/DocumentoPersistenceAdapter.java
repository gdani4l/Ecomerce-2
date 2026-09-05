package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.Documento;
import com.ecomerce.backend_ecomerce.ports.outbound.DocumentoRepositoryPort;
import org.springframework.stereotype.Component;

@Component
public class DocumentoPersistenceAdapter implements DocumentoRepositoryPort {

    private final DocumentoJpaRepository jpaRepository;

    public DocumentoPersistenceAdapter(DocumentoJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Documento guardar(Documento documento) {
        DocumentoEntity entity = new DocumentoEntity();
        entity.setIdUsuario(documento.getIdUsuario());
        entity.setTipoDocumento(DocumentoEntity.TipoDocumento.valueOf(documento.getTipoDocumento()));
        entity.setNumeroDocumento(documento.getNumeroDocumento());

        DocumentoEntity guardado = jpaRepository.save(entity);
        documento.setIdDocumento(guardado.getIdDocumento());
        return documento;
    }
}