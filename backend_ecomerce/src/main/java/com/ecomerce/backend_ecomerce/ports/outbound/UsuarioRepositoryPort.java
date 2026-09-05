package com.ecomerce.backend_ecomerce.ports.outbound;

import com.ecomerce.backend_ecomerce.domain.models.Usuario;
import java.util.Optional;

public interface UsuarioRepositoryPort {
    Usuario guardar(Usuario usuario);
    Optional<Usuario> buscarPorId(Integer id);
    Optional<Usuario> buscarPorCorreo(String correo);
    Optional<Usuario> buscarPorTelefono(String telefono);
}