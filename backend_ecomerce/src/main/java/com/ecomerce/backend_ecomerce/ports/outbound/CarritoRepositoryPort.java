package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.Carrito;
import com.ecomerce.backend_ecomerce.domain.models.DetalleCarrito;
import java.util.List;
import java.util.Optional;

public interface CarritoRepositoryPort {
    Optional<Carrito> findActivoByUsuarioId(Integer idUsuario);

    Carrito saveCarrito(Carrito carrito);

    List<DetalleCarrito> findDetallesByCarritoId(Integer idCarrito);

    Optional<DetalleCarrito> findDetalleByCarritoAndProducto(Integer idCarrito, Integer idProducto);

    DetalleCarrito saveDetalle(DetalleCarrito detalle);

    void deleteDetalle(Integer idDetalleCarrito);

    void deleteDetallesByCarritoId(Integer idCarrito);

    Integer obtenerIdCompradorPorIdUsuario(Integer idUsuario);
}