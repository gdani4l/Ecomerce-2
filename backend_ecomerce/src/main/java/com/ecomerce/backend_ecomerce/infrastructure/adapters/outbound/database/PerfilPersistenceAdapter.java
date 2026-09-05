package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database;

import com.ecomerce.backend_ecomerce.infrastructure.adapters.inbound.web.dto.PerfilUsuarioDto;
import com.ecomerce.backend_ecomerce.ports.outbound.PerfilRepositoryPort;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Component
public class PerfilPersistenceAdapter implements PerfilRepositoryPort {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final VendedorJpaRepository vendedorJpaRepository;
    private final CompradorJpaRepository compradorJpaRepository;
    private final AdministradorJpaRepository administradorJpaRepository;
    private final ProductoJpaRepository productoJpaRepository;
    private final SolicitudProductoJpaRepository solicitudProductoJpaRepository;

    @PersistenceContext
    private EntityManager entityManager;

    public PerfilPersistenceAdapter(UsuarioJpaRepository usuarioJpaRepository,
            VendedorJpaRepository vendedorJpaRepository,
            CompradorJpaRepository compradorJpaRepository,
            AdministradorJpaRepository administradorJpaRepository,
            ProductoJpaRepository productoJpaRepository,
            SolicitudProductoJpaRepository solicitudProductoJpaRepository) {
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.vendedorJpaRepository = vendedorJpaRepository;
        this.compradorJpaRepository = compradorJpaRepository;
        this.administradorJpaRepository = administradorJpaRepository;
        this.productoJpaRepository = productoJpaRepository;
        this.solicitudProductoJpaRepository = solicitudProductoJpaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public PerfilUsuarioDto obtenerResumenPerfil(Integer idUsuario) {
        UsuarioEntity usuario = usuarioJpaRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        PerfilUsuarioDto dto = new PerfilUsuarioDto();
        dto.setIdUsuario(usuario.getIdUsuario());
        dto.setPrimerNombre(usuario.getPrimerNombre());
        dto.setSegundoNombre(usuario.getSegundoNombre());
        dto.setApellidoPaterno(usuario.getApellidoPaterno());
        dto.setApellidoMaterno(usuario.getApellidoMaterno());
        dto.setCorreo(usuario.getCorreo());
        dto.setTelefono(usuario.getTelefono());
        dto.setFechaRegistro(usuario.getFechaRegistro());

        dto.setDepartamento(usuario.getDepartamento());
        dto.setProvincia(usuario.getProvincia());
        dto.setDistrito(usuario.getDistrito());

        boolean isAdmin = administradorJpaRepository.findByIdUsuario(idUsuario).isPresent();
        dto.setEsAdmin(isAdmin);

        List<?> docRows = entityManager
                .createNativeQuery("SELECT tipo_documento, numero_documento FROM documentos WHERE id_usuario = :id")
                .setParameter("id", idUsuario)
                .getResultList();
        if (!docRows.isEmpty()) {
            Object[] row = (Object[]) docRows.get(0);
            dto.setTipoDocumento(row[0] != null ? row[0].toString() : "DNI");
            dto.setNumeroDocumento(row[1] != null ? row[1].toString() : "");
        } else {
            dto.setTipoDocumento("DNI");
            dto.setNumeroDocumento("");
        }

        Optional<CompradorEntity> compradorOpt = compradorJpaRepository.findByIdUsuario(idUsuario);
        if (compradorOpt.isPresent()) {
            CompradorEntity comprador = compradorOpt.get();
            long pedidos = solicitudProductoJpaRepository.findAll().stream()
                    .filter(s -> s.getIdVendedor().equals(comprador.getIdComprador()))
                    .count();
            dto.setCantidadPedidos(pedidos);
        }

        Optional<VendedorEntity> vendedorOpt = vendedorJpaRepository.findByIdUsuario(idUsuario);
        if (vendedorOpt.isPresent()) {
            VendedorEntity vendedor = vendedorOpt.get();
            dto.setEsVendedor(true);
            dto.setNombreTienda(vendedor.getNombreTienda());
            dto.setReputacion(vendedor.getReputacion());

            long productos = productoJpaRepository.findAll().stream()
                    .filter(p -> p.getIdVendedor().equals(vendedor.getIdVendedor()))
                    .count();
            dto.setCantidadProductosPublicados(productos);

            long solicitudes = solicitudProductoJpaRepository.findAll().stream()
                    .filter(s -> s.getIdVendedor().equals(vendedor.getIdVendedor()))
                    .count();
            dto.setCantidadSolicitudesEnviadas(solicitudes);
        } else {
            dto.setEsVendedor(false);
        }

        if (isAdmin) {
            dto.setEsVendedor(false);
        }

        return dto;
    }

    @Override
    @Transactional
    public void actualizarDatosPerfil(PerfilUsuarioDto dto) {
        UsuarioEntity usuario = usuarioJpaRepository.findById(dto.getIdUsuario())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setPrimerNombre(dto.getPrimerNombre());
        usuario.setSegundoNombre(dto.getSegundoNombre());
        usuario.setApellidoPaterno(dto.getApellidoPaterno());
        usuario.setApellidoMaterno(dto.getApellidoMaterno());
        usuario.setCorreo(dto.getCorreo());
        usuario.setTelefono(dto.getTelefono());
        usuario.setDepartamento(dto.getDepartamento());
        usuario.setProvincia(dto.getProvincia());
        usuario.setDistrito(dto.getDistrito());
        usuarioJpaRepository.save(usuario);

        entityManager.createNativeQuery("DELETE FROM documentos WHERE id_usuario = :id")
                .setParameter("id", dto.getIdUsuario())
                .executeUpdate();

        if (dto.getNumeroDocumento() != null && !dto.getNumeroDocumento().trim().isEmpty()) {
            entityManager.createNativeQuery(
                    "INSERT INTO documentos (id_usuario, tipo_documento, numero_documento) VALUES (:id, :tipo, :num)")
                    .setParameter("id", dto.getIdUsuario())
                    .setParameter("tipo", dto.getTipoDocumento() != null ? dto.getTipoDocumento() : "DNI")
                    .setParameter("num", dto.getNumeroDocumento())
                    .executeUpdate();
        }
    }
}