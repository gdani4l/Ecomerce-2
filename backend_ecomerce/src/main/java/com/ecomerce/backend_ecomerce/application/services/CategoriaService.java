package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.Categoria;
import com.ecomerce.backend_ecomerce.ports.outbound.CategoriaRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CategoriaService {
    private final CategoriaRepositoryPort categoriaRepositoryPort;
    private final ProductoRepositoryPort productoRepositoryPort;

    public CategoriaService(CategoriaRepositoryPort categoriaRepositoryPort,
                            ProductoRepositoryPort productoRepositoryPort) {
        this.categoriaRepositoryPort = categoriaRepositoryPort;
        this.productoRepositoryPort = productoRepositoryPort;
    }

    public List<Categoria> obtenerTodas() {
        return categoriaRepositoryPort.obtenerTodas();
    }

    @Transactional
    public Categoria crearCategoria(String nombre, String descripcion) {
        if (categoriaRepositoryPort.existePorNombre(nombre)) {
            throw new IllegalArgumentException("Ya existe una categoría con ese nombre");
        }
        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);
        return categoriaRepositoryPort.guardar(categoria);
    }

    @Transactional
    public Categoria actualizarCategoria(Integer id, String nombre, String descripcion) {
        Categoria categoria = categoriaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada"));
        
        if (!categoria.getNombre().equalsIgnoreCase(nombre) && categoriaRepositoryPort.existePorNombre(nombre)) {
            throw new IllegalArgumentException("Ya existe una categoría con ese nombre");
        }
        
        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);
        return categoriaRepositoryPort.guardar(categoria);
    }

    @Transactional
    public void eliminarCategoria(Integer id) {
        Categoria categoria = categoriaRepositoryPort.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Categoría no encontrada"));

        boolean tieneProductos = productoRepositoryPort.buscarPorFiltros(String.valueOf(id), null)
                .stream()
                .anyMatch(p -> p.getIdCategoria().equals(id));

        if (tieneProductos) {
            throw new IllegalStateException(
                "No se puede eliminar la categoría '" + categoria.getNombre() + 
                "' porque tiene productos asociados. Reasígnelos o elimínelos primero."
            );
        }

        categoriaRepositoryPort.eliminarPorId(id);
    }
}