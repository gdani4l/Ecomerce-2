package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.SolicitudProducto;
import com.ecomerce.backend_ecomerce.ports.inbound.ModeracionSolicitudUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.SolicitudProductoRepositoryPort;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.ProductoJpaRepository;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.ProductoEntity;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.ProductoImagenEntity;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.SolicitudProductoJpaRepository;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.SolicitudProductoEntity;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

public class ModeracionSolicitudService implements ModeracionSolicitudUseCase {

    private final SolicitudProductoRepositoryPort repositoryPort;
    private final SolicitudProductoJpaRepository solicitudJpaRepository;
    private final ProductoJpaRepository productoJpaRepository;

    public ModeracionSolicitudService(SolicitudProductoRepositoryPort repositoryPort,
                                     SolicitudProductoJpaRepository solicitudJpaRepository,
                                     ProductoJpaRepository productoJpaRepository) {
        this.repositoryPort = repositoryPort;
        this.solicitudJpaRepository = solicitudJpaRepository;
        this.productoJpaRepository = productoJpaRepository;
    }

    @Override
    public List<SolicitudProducto> listarPendientes() {
        return repositoryPort.buscarPorEstado("PENDIENTE");
    }

    @Override
    public List<SolicitudProducto> listarHistorial() {
        return repositoryPort.buscarTodas();
    }

    @Override
    @Transactional
    public SolicitudProducto procesar(Integer idSolicitud, String nuevoEstado) {
        SolicitudProductoEntity solicitudEntity = solicitudJpaRepository.findById(idSolicitud)
                .orElseThrow(() -> new IllegalArgumentException("Solicitud no encontrada"));

        if (!"PENDIENTE".equals(solicitudEntity.getEstado())) {
            throw new IllegalStateException("La solicitud ya ha sido procesada previamente");
        }

        solicitudEntity.setEstado(nuevoEstado.toUpperCase());
        solicitudJpaRepository.save(solicitudEntity);

        if ("APROBADO".equalsIgnoreCase(nuevoEstado)) {
            ProductoEntity producto = new ProductoEntity();
            producto.setIdVendedor(solicitudEntity.getIdVendedor());
            producto.setIdCategoria(solicitudEntity.getIdCategoria());
            producto.setNombre(solicitudEntity.getNombre());
            producto.setDescripcion(solicitudEntity.getDescripcion());
            producto.setPrecio(solicitudEntity.getPrecio());
            producto.setStock(solicitudEntity.getStock());
            producto.setEstado("DISPONIBLE");

            if (solicitudEntity.getImagenes() != null) {
                List<ProductoImagenEntity> productoImagenes = solicitudEntity.getImagenes().stream()
                        .map(imgSol -> {
                            ProductoImagenEntity imgProd = new ProductoImagenEntity();
                            imgProd.setUrlImagen(imgSol.getUrlImagen());
                            imgProd.setProducto(producto);
                            return imgProd;
                        }).collect(Collectors.toList());
                producto.setImagenes(productoImagenes);
            }
            productoJpaRepository.save(producto);
        }

        SolicitudProducto d = new SolicitudProducto();
        d.setIdSolicitud(solicitudEntity.getIdSolicitud());
        d.setEstado(solicitudEntity.getEstado());
        return d;
    }
}