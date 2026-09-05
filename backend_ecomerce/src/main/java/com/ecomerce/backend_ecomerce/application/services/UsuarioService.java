package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.Usuario;
import com.ecomerce.backend_ecomerce.ports.inbound.RegistrarUsuarioUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.UsuarioRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.PasswordEncryptorPort;
import java.time.LocalDateTime;

public class UsuarioService implements RegistrarUsuarioUseCase {
    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final PasswordEncryptorPort passwordEncryptorPort;

    public UsuarioService(UsuarioRepositoryPort usuarioRepositoryPort, PasswordEncryptorPort passwordEncryptorPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
        this.passwordEncryptorPort = passwordEncryptorPort;
    }

    @Override
    public Usuario registrar(Usuario usuario) {
        if (usuarioRepositoryPort.buscarPorCorreo(usuario.getCorreo()).isPresent()) {
            throw new IllegalArgumentException("El correo ya se encuentra registrado.");
        }
        if (usuario.getTelefono() != null && !usuario.getTelefono().trim().isEmpty()) {
            if (usuarioRepositoryPort.buscarPorTelefono(usuario.getTelefono()).isPresent()) {
                throw new IllegalArgumentException("El número de teléfono ya se encuentra registrado.");
            }
        }
        usuario.setContrasena(passwordEncryptorPort.encripter(usuario.getContrasena()));
        usuario.setFechaRegistro(LocalDateTime.now());
        usuario.setEstado("ACTIVO");
        return usuarioRepositoryPort.guardar(usuario);
    }
}