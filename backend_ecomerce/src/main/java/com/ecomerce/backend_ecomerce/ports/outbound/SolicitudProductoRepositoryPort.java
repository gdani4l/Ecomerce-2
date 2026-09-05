package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.SolicitudProducto;
import java.util.List;
import java.util.Optional;

public interface SolicitudProductoRepositoryPort {
    SolicitudProducto guardar(SolicitudProducto solicitud);
    List<SolicitudProducto> buscarPorEstado(String estado);
    List<SolicitudProducto> buscarTodas();
    Optional<SolicitudProducto> buscarPorId(Integer idSolicitud);
}