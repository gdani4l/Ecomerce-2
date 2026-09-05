package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.domain.models.SolicitudProducto;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface RegistrarSolicitudUseCase {
    SolicitudProducto ejecutar(SolicitudProducto solicitud, List<MultipartFile> imagenes);
}