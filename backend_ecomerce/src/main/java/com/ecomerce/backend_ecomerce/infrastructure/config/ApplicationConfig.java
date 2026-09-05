package com.ecomerce.backend_ecomerce.infrastructure.config;

import com.ecomerce.backend_ecomerce.application.services.AdminService;
import com.ecomerce.backend_ecomerce.application.services.AuthService;
import com.ecomerce.backend_ecomerce.application.services.CarritoService;
import com.ecomerce.backend_ecomerce.application.services.CategoriaService;
import com.ecomerce.backend_ecomerce.application.services.PerfilService;
import com.ecomerce.backend_ecomerce.application.services.ProductoService;
import com.ecomerce.backend_ecomerce.application.services.ProductoDetalleService;
import com.ecomerce.backend_ecomerce.application.services.UsuarioService;
import com.ecomerce.backend_ecomerce.application.services.VendedorService;
import com.ecomerce.backend_ecomerce.application.services.boleta.BoletaService;
import com.ecomerce.backend_ecomerce.ports.outbound.AdminReportePort;
import com.ecomerce.backend_ecomerce.ports.outbound.UsuarioRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.VendedorRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.DocumentoRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.inbound.ConfirmarPagoUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.GestionarCarritoUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ModeracionSolicitudUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerPerfilUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerProductosInicioUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ProcesarCheckoutUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.ObtenerDetalleProductoUseCase;
import com.ecomerce.backend_ecomerce.ports.inbound.RegistrarSolicitudUseCase;
import com.ecomerce.backend_ecomerce.ports.outbound.AdministradorRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.CarritoRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.CategoriaRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.CompradorRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.PasswordEncryptorPort;
import com.ecomerce.backend_ecomerce.ports.outbound.PerfilRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.PedidoRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoRepositoryPort;
import com.ecomerce.backend_ecomerce.ports.outbound.ProductoDetalleRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public VendedorService vendedorService(VendedorRepositoryPort vendedorRepositoryPort,
            UsuarioRepositoryPort usuarioRepositoryPort,
            DocumentoRepositoryPort documentoRepositoryPort) {
        return new VendedorService(vendedorRepositoryPort, usuarioRepositoryPort, documentoRepositoryPort);
    }

    @Bean
    public UsuarioService usuarioService(UsuarioRepositoryPort usuarioRepositoryPort,
            PasswordEncryptorPort passwordEncryptorPort) {
        return new UsuarioService(usuarioRepositoryPort, passwordEncryptorPort);
    }

    @Bean
    public AuthService authService(UsuarioRepositoryPort usuarioRepositoryPort,
            CompradorRepositoryPort compradorRepositoryPort,
            PasswordEncryptorPort passwordEncryptorPort,
            UsuarioService usuarioService,
            VendedorRepositoryPort vendedorRepositoryPort,
            AdministradorRepositoryPort administradorRepositoryPort) {
        return new AuthService(usuarioRepositoryPort, compradorRepositoryPort, passwordEncryptorPort, usuarioService,
                vendedorRepositoryPort, administradorRepositoryPort);
    }

    @Bean
    public ObtenerProductosInicioUseCase obtenerProductosInicioUseCase(ProductoRepositoryPort productoRepositoryPort) {
        return new ProductoService(productoRepositoryPort);
    }

    @Bean
    public ObtenerDetalleProductoUseCase obtenerDetalleProductoUseCase(
            ProductoDetalleRepositoryPort productoDetalleRepositoryPort) {
        return new ProductoDetalleService(productoDetalleRepositoryPort);
    }

    @Bean
    public RegistrarSolicitudUseCase registrarSolicitudUseCase(
            com.ecomerce.backend_ecomerce.ports.outbound.SolicitudProductoRepositoryPort solicitudProductoRepositoryPort,
            com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.cloudinary.CloudinaryAdapter cloudinaryAdapter) {
        return new com.ecomerce.backend_ecomerce.application.services.SolicitudProductoService(
                solicitudProductoRepositoryPort, cloudinaryAdapter);
    }

    @Bean
    public ModeracionSolicitudUseCase moderacionSolicitudUseCase(
            com.ecomerce.backend_ecomerce.ports.outbound.SolicitudProductoRepositoryPort solicitudProductoRepositoryPort,
            com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.SolicitudProductoJpaRepository solicitudProductoJpaRepository,
            com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.ProductoJpaRepository productoJpaRepository) {
        return new com.ecomerce.backend_ecomerce.application.services.ModeracionSolicitudService(
                solicitudProductoRepositoryPort, solicitudProductoJpaRepository, productoJpaRepository);
    }

    @Bean
    public GestionarCarritoUseCase gestionarCarritoUseCase(
            CarritoRepositoryPort carritoRepositoryPort,
            ProductoRepositoryPort productoRepositoryPort) {
        return new CarritoService(carritoRepositoryPort, productoRepositoryPort);
    }

    @Bean
    public ObtenerPerfilUseCase obtenerPerfilUseCase(PerfilRepositoryPort perfilRepositoryPort) {
        return new PerfilService(perfilRepositoryPort);
    }

    @Bean
    public ProcesarCheckoutUseCase procesarCheckoutUseCase(
            PedidoRepositoryPort pedidoRepositoryPort,
            CarritoRepositoryPort carritoRepositoryPort) {
        return new com.ecomerce.backend_ecomerce.application.services.CheckoutService(
                pedidoRepositoryPort, carritoRepositoryPort);
    }

    @Bean
    public ConfirmarPagoUseCase confirmarPagoUseCase(
            PedidoRepositoryPort pedidoRepositoryPort,
            ProductoRepositoryPort productoRepositoryPort,
            GestionarCarritoUseCase gestionarCarritoUseCase,
            BoletaService boletaService) {
        return new com.ecomerce.backend_ecomerce.application.services.ConfirmarPagoService(
                pedidoRepositoryPort, productoRepositoryPort, gestionarCarritoUseCase, boletaService);
    }

    @Bean
    public CategoriaService categoriaService(CategoriaRepositoryPort categoriaRepositoryPort,
                                             ProductoRepositoryPort productoRepositoryPort) {
        return new CategoriaService(categoriaRepositoryPort, productoRepositoryPort);
    }

    @Bean
    public AdminService adminService(AdminReportePort adminReportePort,
                                     ProductoRepositoryPort productoRepositoryPort) {
        return new AdminService(adminReportePort, productoRepositoryPort);
    }
}
