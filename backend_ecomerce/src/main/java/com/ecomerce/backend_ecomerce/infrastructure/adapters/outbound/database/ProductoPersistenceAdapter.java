package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.Producto;
import com.ecomerce.backend_ecomerce.domain.models.ProductoImagen;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoRepositoryPort;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class ProductoPersistenceAdapter implements ProductoRepositoryPort {
    private final ProductoJpaRepository jpaRepository;
    private final VendedorJpaRepository vendedorJpaRepository;
    private final UsuarioJpaRepository usuarioJpaRepository;

    public ProductoPersistenceAdapter(ProductoJpaRepository jpaRepository,
                                      VendedorJpaRepository vendedorJpaRepository,
                                      UsuarioJpaRepository usuarioJpaRepository) {
        this.jpaRepository = jpaRepository;
        this.vendedorJpaRepository = vendedorJpaRepository;
        this.usuarioJpaRepository = usuarioJpaRepository;
    }

    @Override
    public List<Producto> buscarDisponiblesParaInicio() {
        return jpaRepository.findAll().stream()
                .filter(p -> p.getEstado().equalsIgnoreCase("DISPONIBLE"))
                .filter(p -> {
                    Integer idVendedor = p.getIdVendedor();
                    if (idVendedor == null) return false;
                    return vendedorJpaRepository.findById(idVendedor)
                            .map(VendedorEntity::getIdUsuario)
                            .flatMap(usuarioJpaRepository::findById)
                            .map(u -> "ACTIVO".equalsIgnoreCase(u.getEstado()))
                            .orElse(false);
                })
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Producto> buscarPorFiltros(String categoria, Double precioMax) {
        BigDecimal maxPrecio = (precioMax != null) ? BigDecimal.valueOf(precioMax) : BigDecimal.valueOf(999999);
        return jpaRepository.findAll().stream()
                .filter(p -> p.getEstado().equalsIgnoreCase("DISPONIBLE"))
                .filter(p -> {
                    Integer idVendedor = p.getIdVendedor();
                    if (idVendedor == null) return false;
                    return vendedorJpaRepository.findById(idVendedor)
                            .map(VendedorEntity::getIdUsuario)
                            .flatMap(usuarioJpaRepository::findById)
                            .map(u -> "ACTIVO".equalsIgnoreCase(u.getEstado()))
                            .orElse(false);
                })
                .filter(p -> {
                    if (categoria == null || categoria.isEmpty()) {
                        return true;
                    }
                    return String.valueOf(p.getIdCategoria()).equals(categoria);
                })
                .filter(p -> p.getPrecio().compareTo(maxPrecio) <= 0)
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public List<Producto> buscarPorNombreSugerencias(String nombre) {
        return jpaRepository.findAll().stream()
                .filter(p -> p.getEstado().equalsIgnoreCase("DISPONIBLE"))
                .filter(p -> {
                    Integer idVendedor = p.getIdVendedor();
                    if (idVendedor == null) return false;
                    return vendedorJpaRepository.findById(idVendedor)
                            .map(VendedorEntity::getIdUsuario)
                            .flatMap(usuarioJpaRepository::findById)
                            .map(u -> "ACTIVO".equalsIgnoreCase(u.getEstado()))
                            .orElse(false);
                })
                .filter(p -> p.getNombre().toLowerCase().contains(nombre.toLowerCase()))
                .limit(5)
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Producto> buscarPorId(Integer idProducto) {
        return jpaRepository.findById(idProducto).map(this::toDomain);
    }

    @Override
    public List<Producto> listarTodos() {
        return jpaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void descontarStock(Integer idProducto, Integer cantidad) {
        ProductoEntity entity = jpaRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + idProducto));
        int nuevoStock = entity.getStock() - cantidad;
        if (nuevoStock < 0) {
            nuevoStock = 0;
        }
        entity.setStock(nuevoStock);
        if (nuevoStock == 0) {
            entity.setEstado("NO_DISPONIBLE");
        }
        jpaRepository.save(entity);
    }

    @Override
    @Transactional
    public void actualizarEstado(Integer idProducto, String estado) {
        ProductoEntity entity = jpaRepository.findById(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + idProducto));
        entity.setEstado(estado);
        jpaRepository.save(entity);
    }

    private Producto toDomain(ProductoEntity entity) {
        if (entity == null) return null;
        Producto producto = new Producto();
        producto.setIdProducto(entity.getIdProducto());
        producto.setIdVendedor(entity.getIdVendedor());
        producto.setIdCategoria(entity.getIdCategoria());
        producto.setNombre(entity.getNombre());
        producto.setDescripcion(entity.getDescripcion());
        producto.setPrecio(entity.getPrecio());
        producto.setStock(entity.getStock());
        producto.setEstado(entity.getEstado());
        if (entity.getImagenes() != null) {
            List<ProductoImagen> dominioImagenes = entity.getImagenes().stream()
                    .map(imgEntity -> new ProductoImagen(imgEntity.getIdImagen(), imgEntity.getUrlImagen()))
                    .collect(Collectors.toList());
            producto.setImagenes(dominioImagenes);
        }
        return producto;
    }
}