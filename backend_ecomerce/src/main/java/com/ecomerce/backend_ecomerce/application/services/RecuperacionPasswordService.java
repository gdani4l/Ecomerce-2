package com.ecomerce.backend_ecomerce.application.services;

import com.ecomerce.backend_ecomerce.application.services.boleta.EmailService;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.TokenRecuperacionEntity;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.TokenRecuperacionJpaRepository;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.UsuarioEntity;
import com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.database.UsuarioJpaRepository;
import com.ecomerce.backend_ecomerce.ports.outbound.PasswordEncryptorPort;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
public class RecuperacionPasswordService {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final TokenRecuperacionJpaRepository tokenRepository;
    private final EmailService emailService;
    private final PasswordEncryptorPort passwordEncryptorPort;

    @Value("${app.frontend-url:http://localhost:4200}")
    private String frontendUrl;

    public RecuperacionPasswordService(UsuarioJpaRepository usuarioJpaRepository,
                                       TokenRecuperacionJpaRepository tokenRepository,
                                       EmailService emailService,
                                       PasswordEncryptorPort passwordEncryptorPort) {
        this.usuarioJpaRepository = usuarioJpaRepository;
        this.tokenRepository = tokenRepository;
        this.emailService = emailService;
        this.passwordEncryptorPort = passwordEncryptorPort;
    }

    @Transactional
    public void solicitarRecuperacion(String correo) {
        Optional<UsuarioEntity> usuarioOpt = usuarioJpaRepository.findAll().stream()
                .filter(u -> u.getCorreo() != null && u.getCorreo().equalsIgnoreCase(correo))
                .findFirst();

        if (usuarioOpt.isEmpty()) {
            throw new IllegalArgumentException("No existe una cuenta registrada con ese correo.");
        }

        UsuarioEntity usuario = usuarioOpt.get();

        String token = UUID.randomUUID().toString().replace("-", "")
                + UUID.randomUUID().toString().replace("-", "").substring(0, 8);

        TokenRecuperacionEntity entidad = new TokenRecuperacionEntity();
        entidad.setIdUsuario(usuario.getIdUsuario());
        entidad.setToken(token);
        entidad.setFechaExpiracion(LocalDateTime.now().plusHours(1));
        entidad.setUsado(false);
        tokenRepository.save(entidad);

        String enlace = frontendUrl + "/resetear-password?token=" + token;
        enviarCorreoRecuperacion(usuario.getCorreo(), usuario.getPrimerNombre(), enlace);
    }

    @Async
    public void enviarCorreoRecuperacion(String correo, String nombre, String enlace) {
        String cuerpo = "<div style='font-family:Segoe UI,Arial,sans-serif;color:#333;max-width:520px;margin:auto'>"
                + "<h2 style='color:#0d3c78'>Recuperación de contraseña</h2>"
                + "<p>Hola " + (nombre != null ? nombre : "") + ",</p>"
                + "<p>Recibimos una solicitud para restablecer la contraseña de tu cuenta en E-SHOP. "
                + "Haz clic en el siguiente botón para crear una nueva contraseña:</p>"
                + "<p style='text-align:center;margin:28px 0'>"
                + "<a href='" + enlace + "' style='background:#0d6efd;color:#fff;text-decoration:none;"
                + "padding:12px 28px;border-radius:8px;font-weight:600;display:inline-block'>"
                + "Restablecer contraseña</a></p>"
                + "<p style='font-size:13px;color:#666'>O copia este enlace en tu navegador:<br>"
                + "<a href='" + enlace + "'>" + enlace + "</a></p>"
                + "<p style='font-size:13px;color:#666'>Este enlace caduca en 1 hora. "
                + "Si no solicitaste este cambio, ignora este correo; tu contraseña no se modificará.</p>"
                + "<hr style='border:none;border-top:1px solid #eee'>"
                + "<p style='font-size:12px;color:#888'>E-SHOP Marketplace - Este es un correo automático.</p>"
                + "</div>";

        emailService.enviarCorreoHtml(correo, "Recupera tu contraseña - E-SHOP", cuerpo);
    }

    @Transactional
    public void resetearPassword(String token, String nuevaPassword) {
        TokenRecuperacionEntity entidad = tokenRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("El enlace no es válido."));

        if (Boolean.TRUE.equals(entidad.getUsado())) {
            throw new IllegalArgumentException("Este enlace ya fue utilizado.");
        }

        if (entidad.getFechaExpiracion().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("El enlace ha caducado. Solicita uno nuevo.");
        }

        if (nuevaPassword == null || nuevaPassword.length() < 6) {
            throw new IllegalArgumentException("La contraseña debe tener al menos 6 caracteres.");
        }

        UsuarioEntity usuario = usuarioJpaRepository.findById(entidad.getIdUsuario())
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado."));

        usuario.setContrasena(passwordEncryptorPort.encripter(nuevaPassword));
        usuarioJpaRepository.save(usuario);

        entidad.setUsado(true);
        tokenRepository.save(entidad);
    }

    public void validarToken(String token) {
        TokenRecuperacionEntity entidad = tokenRepository.findByToken(token)
                .orElseThrow(() -> new IllegalArgumentException("El enlace no es válido."));
        if (Boolean.TRUE.equals(entidad.getUsado())) {
            throw new IllegalArgumentException("Este enlace ya fue utilizado.");
        }
        if (entidad.getFechaExpiracion().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("El enlace ha caducado. Solicita uno nuevo.");
        }
    }
}
