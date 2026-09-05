package com.ecomerce.backend_ecomerce.ports.inbound;

import com.ecomerce.backend_ecomerce.domain.models.DetalleCarrito;
import java.util.List;

public interface GestionarCarritoUseCase {
    List<DetalleCarrito> obtenerCarrito(Integer idUsuario);

    List<DetalleCarrito> agregarProducto(Integer idUsuario, Integer idProducto, Integer cantidad);

    List<DetalleCarrito> actualizarCantidad(Integer idUsuario, Integer idProducto, Integer cantidad);

    List<DetalleCarrito> eliminarProducto(Integer idUsuario, Integer idProducto);

    void limpiarCarrito(Integer idUsuario);
}