package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.SolicitudProducto;
import com.ecomerce.backend_ecomerce.domain.models.SolicitudProductoImagen;
import com.ecomerce.backend_ecomerce.ports.outbound.SolicitudProductoRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class SolicitudProductoPersistenceAdapter implements SolicitudProductoRepositoryPort {

    private final SolicitudProductoJpaRepository jpaRepository;
    private final VendedorJpaRepository vendedorJpaRepository;

    public SolicitudProductoPersistenceAdapter(SolicitudProductoJpaRepository jpaRepository, VendedorJpaRepository vendedorJpaRepository) {
        this.jpaRepository = jpaRepository;
        this.vendedorJpaRepository = vendedorJpaRepository;
    }

    @Override
    public SolicitudProducto guardar(SolicitudProducto dominio) {
        SolicitudProductoEntity entity = new SolicitudProductoEntity();
        entity.setIdSolicitud(dominio.getIdSolicitud());
        entity.setIdVendedor(dominio.getIdVendedor());
        entity.setIdCategoria(dominio.getIdCategory());
        entity.setNombre(dominio.getNombre());
        entity.setDescripcion(dominio.getDescripcion());
        entity.setPrecio(dominio.getPrecio());
        entity.setStock(dominio.getStock());
        entity.setEstado(dominio.getEstado());

        if (dominio.getImagenes() != null) {
            List<SolicitudProductoImagenEntity> entityImagenes = dominio.getImagenes().stream()
                    .map(imgDom -> {
                        SolicitudProductoImagenEntity imgEnt = new SolicitudProductoImagenEntity();
                        imgEnt.setIdImagenSolicitud(imgDom.getIdImagenSolicitud());
                        imgEnt.setUrlImagen(imgDom.getUrlImagen());
                        imgEnt.setSolicitud(entity);
                        return imgEnt;
                    }).collect(Collectors.toList());
            entity.setImagenes(entityImagenes);
        }

        SolicitudProductoEntity guardada = jpaRepository.save(entity);
        return mapearADominio(guardada);
    }

    @Override
    public List<SolicitudProducto> buscarPorEstado(String estado) {
        return jpaRepository.findAll().stream()
                .filter(e -> estado.equalsIgnoreCase(e.getEstado()))
                .map(this::mapearADominio)
                .collect(Collectors.toList());
    }

    @Override
    public List<SolicitudProducto> buscarTodas() {
        return jpaRepository.findAll().stream()
                .map(this::mapearADominio)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<SolicitudProducto> buscarPorId(Integer idSolicitud) {
        return jpaRepository.findById(idSolicitud).map(this::mapearADominio);
    }

    private SolicitudProducto mapearADominio(SolicitudProductoEntity entity) {
        SolicitudProducto d = new SolicitudProducto();
        d.setIdSolicitud(entity.getIdSolicitud());
        d.setIdVendedor(entity.getIdVendedor());
        d.setIdCategory(entity.getIdCategoria());
        d.setNombre(entity.getNombre());
        d.setDescripcion(entity.getDescripcion());
        d.setPrecio(entity.getPrecio());
        d.setStock(entity.getStock());
        d.setFechaSolicitud(entity.getFechaSolicitud());
        d.setEstado(entity.getEstado());
        
        vendedorJpaRepository.findById(entity.getIdVendedor()).ifPresent(v -> {
            d.setNombreTienda(v.getNombreTienda());
        });

        if (entity.getImagenes() != null) {
            d.setImagenes(entity.getImagenes().stream()
                    .map(i -> new SolicitudProductoImagen(i.getIdImagenSolicitud(), entity.getIdSolicitud(), i.getUrlImagen()))
                    .collect(Collectors.toList()));
        }
        return d;
    }
}