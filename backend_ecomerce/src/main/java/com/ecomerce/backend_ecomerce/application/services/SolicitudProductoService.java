package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.SolicitudProducto;
import com.ecomerce.backend_ecomerce.domain.models.SolicitudProductoImagen;
import com.ecomerce.backend_ecomerce.ports.inbound.RegistrarSolicitudUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.SolicitudProductoRepositoryPort;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.cloudinary.CloudinaryAdapter;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SolicitudProductoService implements RegistrarSolicitudUseCase {

    private final SolicitudProductoRepositoryPort repositoryPort;
    private final CloudinaryAdapter cloudinaryAdapter;

    public SolicitudProductoService(SolicitudProductoRepositoryPort repositoryPort,
            CloudinaryAdapter cloudinaryAdapter) {
        this.repositoryPort = repositoryPort;
        this.cloudinaryAdapter = cloudinaryAdapter;
    }

    @Override
    @Transactional
    public SolicitudProducto ejecutar(SolicitudProducto solicitud, List<MultipartFile> imagenes) {
        solicitud.setEstado("PENDIENTE");
        List<SolicitudProductoImagen> urlsCargadas = new ArrayList<>();

        if (imagenes != null && !imagenes.isEmpty()) {
            for (MultipartFile archivo : imagenes) {
                if (archivo != null && !archivo.isEmpty()) {
                    try {
                        String url = cloudinaryAdapter.subirImagen(archivo);
                        SolicitudProductoImagen img = new SolicitudProductoImagen();
                        img.setUrlImagen(url);
                        urlsCargadas.add(img);
                    } catch (IOException e) {
                        throw new RuntimeException("Error cargando archivos: " + e.getMessage(), e);
                    }
                }
            }
        }
        solicitud.setImagenes(urlsCargadas);
        return repositoryPort.guardar(solicitud);
    }
}