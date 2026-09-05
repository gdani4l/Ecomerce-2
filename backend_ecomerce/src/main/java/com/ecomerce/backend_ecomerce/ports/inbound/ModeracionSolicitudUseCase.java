package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.domain.models.SolicitudProducto;
import java.util.List;

public interface ModeracionSolicitudUseCase {
    List<SolicitudProducto> listarPendientes();
    List<SolicitudProducto> listarHistorial();
    SolicitudProducto procesar(Integer idSolicitud, String nuevoEstado);
}