package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.Comprador;
import com.ecomerce.backend_ecomerce.domain.models.Usuario;
import com.ecomerce.backend_ecomerce.ports.inbound.LoginUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.RegistrarUsuarioUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.CompradorRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.PasswordEncryptorPort;
import com.ecomerce.backend_ecomerce.ports.outbound.UsuarioRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.AdministradorRepositoryPort;
import java.util.ArrayList;
import java.util.List;

public class AuthService implements LoginUseCase {
    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final CompradorRepositoryPort compradorRepositoryPort;
    private final PasswordEncryptorPort passwordEncryptorPort;
    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;
    private final VendedorRepositoryPort vendedorRepositoryPort;
    private final AdministradorRepositoryPort administradorRepositoryPort;

    public AuthService(UsuarioRepositoryPort usuarioRepositoryPort,
            CompradorRepositoryPort compradorRepositoryPort,
            PasswordEncryptorPort passwordEncryptorPort,
            RegistrarUsuarioUseCase registrarUsuarioUseCase,
            VendedorRepositoryPort vendedorRepositoryPort,
            AdministradorRepositoryPort administradorRepositoryPort) {
        this.usuarioRepositoryPort = usuarioRepositoryPort;
        this.compradorRepositoryPort = compradorRepositoryPort;
        this.passwordEncryptorPort = passwordEncryptorPort;
        this.registrarUsuarioUseCase = registrarUsuarioUseCase;
        this.vendedorRepositoryPort = vendedorRepositoryPort;
        this.administradorRepositoryPort = administradorRepositoryPort;
    }

    @Override
    public Usuario login(String correo, String contrasena) {
        Usuario usuario = usuarioRepositoryPort.buscarPorCorreo(correo)
                .orElseThrow(() -> new IllegalArgumentException("Credenciales incorrectas."));

        if (!passwordEncryptorPort.verificar(contrasena, usuario.getContrasena())) {
            throw new IllegalArgumentException("Credenciales incorrectas.");
        }

        if (usuario.getEstado() == null || !usuario.getEstado().equalsIgnoreCase("ACTIVO")) {
            throw new IllegalArgumentException("Tu cuenta ha sido desactivada. Contacta con el administrador.");
        }

        usuario.setRoles(construirRoles(usuario.getIdUsuario()));
        usuario.setContrasena(null);
        return usuario;
    }

    public Usuario obtenerConRoles(Integer idUsuario) {
        Usuario usuario = usuarioRepositoryPort.buscarPorId(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado."));

        if (usuario.getEstado() == null || !usuario.getEstado().equalsIgnoreCase("ACTIVO")) {
            throw new IllegalArgumentException("Tu cuenta ha sido desactivada. Contacta con el administrador.");
        }

        usuario.setRoles(construirRoles(usuario.getIdUsuario()));
        usuario.setContrasena(null);
        return usuario;
    }

    private List<String> construirRoles(Integer idUsuario) {
        List<String> listaRoles = new ArrayList<>();
        listaRoles.add("COMPRADOR");

        if (vendedorRepositoryPort.buscarPorUsuarioId(idUsuario).isPresent()) {
            listaRoles.add("VENDEDOR");
        }

        if (administradorRepositoryPort.buscarPorUsuarioId(idUsuario).isPresent()) {
            listaRoles.add("ADMIN");
        }

        return listaRoles;
    }

    public Comprador registrarComprador(Usuario usuario) {
        Usuario usuarioGuardado = registrarUsuarioUseCase.registrar(usuario);
        Comprador comprador = new Comprador();
        comprador.setUsuario(usuarioGuardado);
        return compradorRepositoryPort.guardar(comprador);
    }

    public String obtenerEstado(Integer idUsuario) {
        return usuarioRepositoryPort.buscarPorId(idUsuario)
                .map(Usuario::getEstado)
                .orElse(null);
    }
}