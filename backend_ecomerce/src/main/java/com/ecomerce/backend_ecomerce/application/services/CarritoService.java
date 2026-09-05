package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.Carrito;
import com.ecomerce.backend_ecomerce.domain.models.DetalleCarrito;
import com.ecomerce.backend_ecomerce.domain.models.Producto;
import com.ecomerce.backend_ecomerce.ports.inbound.GestionarCarritoUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.CarritoRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoRepositoryPort;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class CarritoService implements GestionarCarritoUseCase {

    private final CarritoRepositoryPort carritoRepositoryPort;
    private final ProductoRepositoryPort productoRepositoryPort;

    public CarritoService(CarritoRepositoryPort carritoRepositoryPort, ProductoRepositoryPort productoRepositoryPort) {
        this.carritoRepositoryPort = carritoRepositoryPort;
        this.productoRepositoryPort = productoRepositoryPort;
    }

    private Carrito obtenerOCrearCarritoActivo(Integer idUsuario) {
        return carritoRepositoryPort.findActivoByUsuarioId(idUsuario)
                .orElseGet(() -> {
                    Integer idComprador = carritoRepositoryPort.obtenerIdCompradorPorIdUsuario(idUsuario);
                    Carrito nuevo = new Carrito(null, idComprador, LocalDateTime.now(), "ACTIVO");
                    return carritoRepositoryPort.saveCarrito(nuevo);
                });
    }

    @Override
    public List<DetalleCarrito> obtenerCarrito(Integer idUsuario) {
        Carrito carrito = obtenerOCrearCarritoActivo(idUsuario);
        return carritoRepositoryPort.findDetallesByCarritoId(carrito.getIdCarrito());
    }

    @Override
    public List<DetalleCarrito> agregarProducto(Integer idUsuario, Integer idProducto, Integer cantidad) {
        Carrito carrito = obtenerOCrearCarritoActivo(idUsuario);
        Producto producto = productoRepositoryPort.buscarPorId(idProducto)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (producto.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente disponible");
        }

        DetalleCarrito detalle = carritoRepositoryPort.findDetalleByCarritoAndProducto(carrito.getIdCarrito(), idProducto)
                .orElse(new DetalleCarrito(null, carrito.getIdCarrito(), producto, 0, BigDecimal.ZERO));

        int nuevaCantidad = detalle.getCantidad() + cantidad;
        if (producto.getStock() < nuevaCantidad) {
            throw new RuntimeException("No se puede añadir esa cantidad. Supera el stock.");
        }

        detalle.setCantidad(nuevaCantidad);
        detalle.setSubtotal(producto.getPrecio().multiply(BigDecimal.valueOf(nuevaCantidad)));
        carritoRepositoryPort.saveDetalle(detalle);

        return carritoRepositoryPort.findDetallesByCarritoId(carrito.getIdCarrito());
    }

    @Override
    public List<DetalleCarrito> actualizarCantidad(Integer idUsuario, Integer idProducto, Integer cantidad) {
        Carrito carrito = obtenerOCrearCarritoActivo(idUsuario);
        if (cantidad <= 0) {
            return eliminarProducto(idUsuario, idProducto);
        }

        DetalleCarrito detalle = carritoRepositoryPort.findDetalleByCarritoAndProducto(carrito.getIdCarrito(), idProducto)
                .orElseThrow(() -> new RuntimeException("El producto no existe en tu carrito"));

        Producto producto = detalle.getProducto();
        if (producto.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente");
        }

        detalle.setCantidad(cantidad);
        detalle.setSubtotal(producto.getPrecio().multiply(BigDecimal.valueOf(cantidad)));
        carritoRepositoryPort.saveDetalle(detalle);

        return carritoRepositoryPort.findDetallesByCarritoId(carrito.getIdCarrito());
    }

    @Override
    public List<DetalleCarrito> eliminarProducto(Integer idUsuario, Integer idProducto) {
        Carrito carrito = obtenerOCrearCarritoActivo(idUsuario);
        carritoRepositoryPort.findDetalleByCarritoAndProducto(carrito.getIdCarrito(), idProducto)
                .ifPresent(detalle -> carritoRepositoryPort.deleteDetalle(detalle.getIdDetalleCarrito()));

        return carritoRepositoryPort.findDetallesByCarritoId(carrito.getIdCarrito());
    }

    @Override
    public void limpiarCarrito(Integer idUsuario) {
        carritoRepositoryPort.findActivoByUsuarioId(idUsuario)
                .ifPresent(carrito -> carritoRepositoryPort.deleteDetallesByCarritoId(carrito.getIdCarrito()));
    }
}