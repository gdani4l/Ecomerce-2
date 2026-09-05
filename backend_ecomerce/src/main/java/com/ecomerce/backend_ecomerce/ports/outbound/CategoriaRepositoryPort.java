package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.Categoria;
import java.util.List;
import java.util.Optional;

public interface CategoriaRepositoryPort {
    List<Categoria> obtenerTodas();
    
    Categoria guardar(Categoria categoria);
    Optional<Categoria> buscarPorId(Integer id);
    void eliminarPorId(Integer id);
    boolean existePorNombre(String nombre);
}