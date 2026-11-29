package com.ecomerce.backend_ecomerce.infrastructure.config;

import com.ecomerce.backend_ecomerce.ports.outbound.UsuarioRepositoryPort;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthInterceptor implements HandlerInterceptor {

    private final JwtService jwtService;
    private final UsuarioRepositoryPort usuarioRepositoryPort;

    public JwtAuthInterceptor(JwtService jwtService, UsuarioRepositoryPort usuarioRepositoryPort) {
        this.jwtService = jwtService;
        this.usuarioRepositoryPort = usuarioRepositoryPort;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws IOException {
        String metodo = request.getMethod();
        if ("OPTIONS".equalsIgnoreCase(metodo)) {
            return true;
        }

        String ruta = request.getRequestURI();
        if (esPublico(ruta, metodo)) {
            return true;
        }

        String cabecera = request.getHeader("Authorization");
        if (cabecera == null || !cabecera.startsWith("Bearer ")) {
            return responder(response, HttpStatus.UNAUTHORIZED, "No autenticado.", "NO_AUTENTICADO");
        }

        Claims claims;
        try {
            claims = jwtService.validarToken(cabecera.substring(7));
        } catch (JwtException | IllegalArgumentException e) {
            return responder(response, HttpStatus.UNAUTHORIZED, "Sesión inválida o expirada.", "TOKEN_INVALIDO");
        }

        Integer idUsuario;
        try {
            idUsuario = Integer.valueOf(claims.getSubject());
        } catch (NumberFormatException e) {
            return responder(response, HttpStatus.UNAUTHORIZED, "Sesión inválida.", "TOKEN_INVALIDO");
        }

        boolean activo = usuarioRepositoryPort.buscarPorId(idUsuario)
                .map(usuario -> usuario.getEstado() != null && usuario.getEstado().equalsIgnoreCase("ACTIVO"))
                .orElse(false);
        if (!activo) {
            return responder(response, HttpStatus.FORBIDDEN,
                    "Tu cuenta ha sido desactivada. Contacta con el administrador.", "USUARIO_INACTIVO");
        }

        Object rolesClaim = claims.get("roles");
        List<String> roles = rolesClaim instanceof List<?> lista
                ? lista.stream().map(String::valueOf).toList()
                : List.of();

        if (requiereRol(ruta, metodo, "ADMIN") && !tieneRol(roles, "ADMIN")) {
            return responder(response, HttpStatus.FORBIDDEN, "No tienes permisos para esta acción.", "SIN_PERMISO");
        }
        if (requiereRol(ruta, metodo, "VENDEDOR") && !tieneRol(roles, "VENDEDOR") && !tieneRol(roles, "ADMIN")) {
            return responder(response, HttpStatus.FORBIDDEN, "No tienes permisos para esta acción.", "SIN_PERMISO");
        }

        request.setAttribute("idUsuario", idUsuario);
        request.setAttribute("correo", claims.get("correo", String.class));
        request.setAttribute("roles", roles);
        return true;
    }

    private boolean esPublico(String ruta, String metodo) {
        if (ruta.equals("/api/auth/login") || ruta.equals("/api/auth/registro-comprador")
                || ruta.startsWith("/api/recuperacion/") || ruta.equals("/api/usuarios")
                || ruta.equals("/api/health")) {
            return true;
        }
        return "GET".equalsIgnoreCase(metodo)
                && (ruta.startsWith("/api/productos") || ruta.startsWith("/api/categorias"))
                && !ruta.startsWith("/api/productos/registrar");
    }

    private boolean requiereRol(String ruta, String metodo, String rol) {
        if ("ADMIN".equals(rol)) {
            return ruta.startsWith("/api/admin")
                    || ruta.startsWith("/api/boletas-admin")
                    || ruta.equals("/api/boletas/admin")
                    || ruta.equals("/api/solicitudes/pendientes")
                    || ruta.startsWith("/api/productos/registrar")
                    || (ruta.startsWith("/api/solicitudes/") && ruta.endsWith("/estado")
                            && "PUT".equalsIgnoreCase(metodo));
        }
        if ("VENDEDOR".equals(rol)) {
            return ruta.startsWith("/api/vendedor-reportes")
                    || ruta.startsWith("/api/boletas/vendedor")
                    || ruta.equals("/api/solicitudes/registrar");
        }
        return false;
    }

    private boolean tieneRol(List<String> roles, String rol) {
        return roles.stream().anyMatch(r -> rol.equalsIgnoreCase(r));
    }

    private boolean responder(HttpServletResponse response, HttpStatus status, String mensaje, String codigo)
            throws IOException {
        response.setStatus(status.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write("{\"error\":\"" + mensaje + "\",\"codigo\":\"" + codigo + "\"}");
        return false;
    }
}
