package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.Categoria;
import com.ecomerce.backend_ecomerce.ports.outbound.CategoriaRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class CategoriaPersistenceAdapter implements CategoriaRepositoryPort {
    private final CategoriaJpaRepository jpaRepository;

    public CategoriaPersistenceAdapter(CategoriaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public List<Categoria> obtenerTodas() {
        return jpaRepository.findAll().stream()
                .map(entity -> new Categoria(entity.getIdCategoria(), entity.getNombre(), entity.getDescripcion()))
                .collect(Collectors.toList());
    }

    @Override
    public Categoria guardar(Categoria categoria) {
        CategoriaEntity entity = new CategoriaEntity();
        entity.setIdCategoria(categoria.getIdCategoria());
        entity.setNombre(categoria.getNombre());
        entity.setDescripcion(categoria.getDescripcion());
        CategoriaEntity saved = jpaRepository.save(entity);
        return new Categoria(saved.getIdCategoria(), saved.getNombre(), saved.getDescripcion());
    }

    @Override
    public Optional<Categoria> buscarPorId(Integer id) {
        return jpaRepository.findById(id)
                .map(entity -> new Categoria(entity.getIdCategoria(), entity.getNombre(), entity.getDescripcion()));
    }

    @Override
    public void eliminarPorId(Integer id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existePorNombre(String nombre) {
        return jpaRepository.findAll().stream()
                .anyMatch(e -> e.getNombre().equalsIgnoreCase(nombre.trim()));
    }
}