package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.Carrito;
import com.ecomerce.backend_ecomerce.domain.models.DetalleCarrito;
import com.ecomerce.backend_ecomerce.domain.models.Producto;
import com.ecomerce.backend_ecomerce.domain.models.ProductoImagen;
import com.ecomerce.backend_ecomerce.ports.outbound.CarritoRepositoryPort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class CarritoPersistenceAdapter implements CarritoRepositoryPort {

    private final CarritoJpaRepository carritoJpaRepository;
    private final DetalleCarritoJpaRepository detalleCarritoJpaRepository;
    private final CompradorJpaRepository compradorJpaRepository;
    private final ProductoJpaRepository productoJpaRepository;

    public CarritoPersistenceAdapter(CarritoJpaRepository carritoJpaRepository,
            DetalleCarritoJpaRepository detalleCarritoJpaRepository,
            CompradorJpaRepository compradorJpaRepository,
            ProductoJpaRepository productoJpaRepository) {
        this.carritoJpaRepository = carritoJpaRepository;
        this.detalleCarritoJpaRepository = detalleCarritoJpaRepository;
        this.compradorJpaRepository = compradorJpaRepository;
        this.productoJpaRepository = productoJpaRepository;
    }

    private Carrito toDomain(CarritoEntity entity) {
        return new Carrito(entity.getIdCarrito(), entity.getIdComprador(), entity.getFechaCreacion(),
                entity.getEstado());
    }

    private CarritoEntity toEntity(Carrito domain) {
        CarritoEntity entity = new CarritoEntity();
        entity.setIdCarrito(domain.getIdCarrito());
        entity.setIdComprador(domain.getIdComprador());
        entity.setFechaCreacion(domain.getFechaCreacion());
        entity.setEstado(domain.getEstado());
        return entity;
    }

    private DetalleCarrito toDomainDetalle(DetalleCarritoEntity entity) {
        Producto prod = new Producto();

        if (entity.getProducto() != null) {
            prod.setIdProducto(entity.getProducto().getIdProducto());
            prod.setNombre(entity.getProducto().getNombre());
            prod.setPrecio(entity.getProducto().getPrecio());
            prod.setStock(entity.getProducto().getStock());
            prod.setEstado(entity.getProducto().getEstado());

            try {
                if (entity.getProducto().getImagenes() != null) {
                    List<ProductoImagen> dominioImagenes = entity.getProducto().getImagenes().stream()
                            .map(imgEntity -> new ProductoImagen(imgEntity.getIdImagen(), imgEntity.getUrlImagen()))
                            .collect(Collectors.toList());
                    prod.setImagenes(dominioImagenes);
                } else {
                    prod.setImagenes(new ArrayList<>());
                }
            } catch (Exception e) {
                prod.setImagenes(new ArrayList<>());
            }
        } else {
            prod.setImagenes(new ArrayList<>());
        }

        return new DetalleCarrito(entity.getIdDetalleCarrito(), entity.getIdCarrito(), prod, entity.getCantidad(),
                entity.getSubtotal());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Carrito> findActivoByUsuarioId(Integer idUsuario) {
        return carritoJpaRepository.findCarritoActivoPorIdUsuario(idUsuario, "ACTIVO")
                .map(this::toDomain);
    }

    @Override
    @Transactional
    public Carrito saveCarrito(Carrito carrito) {
        CarritoEntity saved = carritoJpaRepository.save(toEntity(carrito));
        return toDomain(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<DetalleCarrito> findDetallesByCarritoId(Integer idCarrito) {
        return detalleCarritoJpaRepository.findByIdCarrito(idCarrito).stream().map(this::toDomainDetalle)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<DetalleCarrito> findDetalleByCarritoAndProducto(Integer idCarrito, Integer idProducto) {
        return detalleCarritoJpaRepository.findByIdCarritoAndProductoIdProducto(idCarrito, idProducto)
                .map(this::toDomainDetalle);
    }

    @Override
    @Transactional
    public DetalleCarrito saveDetalle(DetalleCarrito detalle) {
        DetalleCarritoEntity entity = new DetalleCarritoEntity();
        entity.setIdDetalleCarrito(detalle.getIdDetalleCarrito());
        entity.setIdCarrito(detalle.getIdCarrito());

        ProductoEntity prodEntity = productoJpaRepository.findById(detalle.getProducto().getIdProducto())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado para el detalle"));
        entity.setProducto(prodEntity);

        entity.setCantidad(detalle.getCantidad());
        entity.setSubtotal(detalle.getSubtotal());

        DetalleCarritoEntity saved = detalleCarritoJpaRepository.save(entity);
        return toDomainDetalle(saved);
    }

    @Override
    @Transactional
    public void deleteDetalle(Integer idDetalleCarrito) {
        detalleCarritoJpaRepository.deleteById(idDetalleCarrito);
    }

    @Override
    @Transactional
    public void deleteDetallesByCarritoId(Integer idCarrito) {
        detalleCarritoJpaRepository.deleteByIdCarrito(idCarrito);
    }

    @Override
    @Transactional(readOnly = true)
    public Integer obtenerIdCompradorPorIdUsuario(Integer idUsuario) {
        return compradorJpaRepository.findByIdUsuario(idUsuario)
                .map(CompradorEntity::getIdComprador)
                .orElseThrow(() -> new RuntimeException("El usuario no tiene perfil de comprador"));
    }
}