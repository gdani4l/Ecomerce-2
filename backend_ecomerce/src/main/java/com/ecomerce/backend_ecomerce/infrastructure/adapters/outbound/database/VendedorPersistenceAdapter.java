package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.Vendedor;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorRepositoryPort;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class VendedorPersistenceAdapter implements VendedorRepositoryPort {

    private final VendedorJpaRepository vendedorJpaRepository;

    public VendedorPersistenceAdapter(VendedorJpaRepository vendedorJpaRepository) {
        this.vendedorJpaRepository = vendedorJpaRepository;
    }

    @Override
    public Vendedor guardar(Vendedor vendedor) {
        VendedorEntity entity = new VendedorEntity();
        entity.setIdVendedor(vendedor.getIdVendedor());
        entity.setIdUsuario(vendedor.getUsuario().getIdUsuario());
        entity.setNombreTienda(vendedor.getNombreTienda());
        entity.setReputacion(BigDecimal.valueOf(vendedor.getReputacion()));

        VendedorEntity entityGuardada = vendedorJpaRepository.save(entity);

        vendedor.setIdVendedor(entityGuardada.getIdVendedor());
        return vendedor;
    }

    @Override
    public Optional<Vendedor> buscarPorId(Integer id) {
        return vendedorJpaRepository.findById(id)
                .map(entity -> {
                    Vendedor v = new Vendedor();
                    v.setIdVendedor(entity.getIdVendedor());
                    v.setNombreTienda(entity.getNombreTienda());
                    v.setReputacion(entity.getReputacion().doubleValue());
                    return v;
                });
    }

    @Override
    public Optional<Vendedor> buscarPorUsuarioId(Integer idUsuario) {
        return vendedorJpaRepository.findAll().stream()
                .filter(v -> v.getIdUsuario().equals(idUsuario))
                .findFirst()
                .map(entity -> {
                    Vendedor v = new Vendedor();
                    v.setIdVendedor(entity.getIdVendedor());
                    v.setNombreTienda(entity.getNombreTienda());
                    v.setReputacion(entity.getReputacion().doubleValue());
                    return v;
                });
    }

    @Override
    public List<Vendedor> findAll() {
        return vendedorJpaRepository.findAll().stream()
                .map(entity -> {
                    Vendedor v = new Vendedor();
                    v.setIdVendedor(entity.getIdVendedor());
                    v.setNombreTienda(entity.getNombreTienda());
                    v.setReputacion(entity.getReputacion() != null ? entity.getReputacion().doubleValue() : 0.0);
                    return v;
                })
                .collect(Collectors.toList());
    }
}