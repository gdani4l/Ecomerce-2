package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.ProductoDetalleDto;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoDetalleRepositoryPort;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Component
public class ProductoDetallePersistenceAdapter implements ProductoDetalleRepositoryPort {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional(readOnly = true)
    public ProductoDetalleDto obtenerDetalle(Integer idProducto) {
        String sql = "SELECT p.id_producto, p.nombre, p.descripcion, p.precio, p.stock, p.estado, " +
                "p.id_categoria, c.nombre as categoria_nombre, v.nombre_tienda, v.reputacion " +
                "FROM producto p " +
                "JOIN categoria c ON p.id_categoria = c.id_categoria " +
                "JOIN vendedor v ON p.id_vendedor = v.id_vendedor " +
                "WHERE p.id_producto = :id";

        Object[] result = (Object[]) entityManager.createNativeQuery(sql)
                .setParameter("id", idProducto)
                .getSingleResult();

        ProductoDetalleDto dto = new ProductoDetalleDto();
        dto.setIdProducto(((Number) result[0]).intValue());
        dto.setNombre((String) result[1]);
        dto.setDescripcion((String) result[2]);
        dto.setPrecio(new BigDecimal(result[3].toString()));
        dto.setStock(((Number) result[4]).intValue());
        dto.setEstado((String) result[5]);
        dto.setIdCategoria(((Number) result[6]).intValue());
        dto.setNombreCategoria((String) result[7]);
        dto.setNombreTienda((String) result[8]);
        dto.setReputacionTienda(result[9] != null ? ((Number) result[9]).doubleValue() : 0.0);

        @SuppressWarnings("unchecked")
        List<String> imagenes = entityManager
                .createNativeQuery("SELECT url_imagen FROM producto_imagen WHERE id_producto = :id")
                .setParameter("id", idProducto)
                .getResultList();
        dto.setImagenes(imagenes);

        return dto;
    }
}
