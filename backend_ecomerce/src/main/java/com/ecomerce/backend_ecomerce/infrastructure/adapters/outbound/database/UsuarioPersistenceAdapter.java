package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.domain.models.Usuario;
import com.ecomerce.backend_ecomerce.ports.outbound.UsuarioRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.Optional;

@Component
public class UsuarioPersistenceAdapter implements UsuarioRepositoryPort {
    private final UsuarioJpaRepository usuarioJpaRepository;

    public UsuarioPersistenceAdapter(UsuarioJpaRepository usuarioJpaRepository) {
        this.usuarioJpaRepository = usuarioJpaRepository;
    }

    @Override
    public Usuario guardar(Usuario usuario) {
        UsuarioEntity entity = toEntity(usuario);
        UsuarioEntity entityGuardada = usuarioJpaRepository.save(entity);
        usuario.setIdUsuario(entityGuardada.getIdUsuario());
        usuario.setFechaRegistro(entityGuardada.getFechaRegistro());
        return usuario;
    }

    @Override
    public Optional<Usuario> buscarPorId(Integer id) {
        return usuarioJpaRepository.findById(id).map(this::mapToDomain);
    }

    @Override
    public Optional<Usuario> buscarPorCorreo(String correo) {
        return usuarioJpaRepository.findAll().stream()
                .filter(u -> u.getCorreo().equalsIgnoreCase(correo))
                .findFirst()
                .map(this::mapToDomain);
    }

    @Override
    public Optional<Usuario> buscarPorTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            return Optional.empty();
        }
        return usuarioJpaRepository.findByTelefono(telefono).map(this::mapToDomain);
    }

    private Usuario mapToDomain(UsuarioEntity entity) {
        if (entity == null) return null;
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(entity.getIdUsuario());
        usuario.setPrimerNombre(entity.getPrimerNombre());
        usuario.setSegundoNombre(entity.getSegundoNombre());
        usuario.setApellidoPaterno(entity.getApellidoPaterno());
        usuario.setApellidoMaterno(entity.getApellidoMaterno());
        usuario.setCorreo(entity.getCorreo());
        usuario.setContrasena(entity.getContrasena());
        usuario.setTelefono(entity.getTelefono());
        usuario.setFechaRegistro(entity.getFechaRegistro());
        usuario.setDepartamento(entity.getDepartamento());
        usuario.setProvincia(entity.getProvincia());
        usuario.setDistrito(entity.getDistrito());
        usuario.setEstado(entity.getEstado());
        return usuario;
    }

    private UsuarioEntity toEntity(Usuario domain) {
        if (domain == null) return null;
        UsuarioEntity entity = new UsuarioEntity();
        entity.setIdUsuario(domain.getIdUsuario());
        entity.setPrimerNombre(domain.getPrimerNombre());
        entity.setSegundoNombre(domain.getSegundoNombre());
        entity.setApellidoPaterno(domain.getApellidoPaterno());
        entity.setApellidoMaterno(domain.getApellidoMaterno());
        entity.setCorreo(domain.getCorreo());
        entity.setContrasena(domain.getContrasena());
        entity.setTelefono(domain.getTelefono());
        entity.setFechaRegistro(domain.getFechaRegistro());
        entity.setDepartamento(domain.getDepartamento());
        entity.setProvincia(domain.getProvincia());
        entity.setDistrito(domain.getDistrito());
        entity.setEstado(domain.getEstado());
        return entity;
    }
}