package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.domain.models.Documento;
import com.ecomerce.backend_ecomerce.domain.models.Usuario;
import com.ecomerce.backend_ecomerce.domain.models.Vendedor;
import com.ecomerce.backend_ecomerce.ports.inbound.RegistrarVendedorUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.DocumentoRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.UsuarioRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorRepositoryPort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class VendedorService implements RegistrarVendedorUseCase {

    private final VendedorRepositoryPort vendedorRepositoryPort;
    private final UsuarioRepositoryPort usuarioRepositoryPort;
    private final DocumentoRepositoryPort documentoRepositoryPort;

    public VendedorService(VendedorRepositoryPort vendedorRepositoryPort,
                           UsuarioRepositoryPort usuarioRepositoryPort,
                           DocumentoRepositoryPort documentoRepositoryPort) {
        this.vendedorRepositoryPort = vendedorRepositoryPort;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
        this.documentoRepositoryPort = documentoRepositoryPort;
    }

    @Override
    @Transactional
    public Vendedor registrarComoVendedor(Integer idUsuario, String nombreTienda, Documento documento,
                                          String departamento, String provincia, String distrito) {
        Usuario usuario = usuarioRepositoryPort.buscarPorId(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("El usuario con ID " + idUsuario + " no existe."));

        if (nombreTienda == null || nombreTienda.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la tienda es obligatorio.");
        }

        usuario.setDepartamento(departamento);
        usuario.setProvincia(provincia);
        usuario.setDistrito(distrito);
        usuarioRepositoryPort.guardar(usuario);

        documentoRepositoryPort.guardar(documento);

        Vendedor vendedor = new Vendedor();
        vendedor.setUsuario(usuario);
        vendedor.setNombreTienda(nombreTienda.trim());
        vendedor.setReputacion(5.00);

        return vendedorRepositoryPort.guardar(vendedor);
    }
}
