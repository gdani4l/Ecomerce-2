package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.Producto;
import java.util.List;
import java.util.Optional;

public interface ProductoRepositoryPort {
    List<Producto> buscarDisponiblesParaInicio();

    List<Producto> buscarPorFiltros(String categoria, Double precioMax);

    List<Producto> buscarPorNombreSugerencias(String nombre);

    Optional<Producto> buscarPorId(Integer idProducto);

    List<Producto> listarTodos();

    void descontarStock(Integer idProducto, Integer cantidad);

    void actualizarEstado(Integer idProducto, String estado);
}
