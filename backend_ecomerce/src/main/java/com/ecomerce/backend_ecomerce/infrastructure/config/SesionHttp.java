package com.ecomerce.backend_ecomerce.infrastructure.config;

import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

public final class SesionHttp {

    private SesionHttp() {
    }

    public static Integer idUsuario(HttpServletRequest request) {
        Object valor = request.getAttribute("idUsuario");
        return valor instanceof Integer ? (Integer) valor : null;
    }

    public static String correo(HttpServletRequest request) {
        Object valor = request.getAttribute("correo");
        return valor instanceof String ? (String) valor : null;
    }

    public static boolean tieneRol(HttpServletRequest request, String rol) {
        Object valor = request.getAttribute("roles");
        if (!(valor instanceof List<?> roles)) {
            return false;
        }
        return roles.stream().anyMatch(r -> rol.equalsIgnoreCase(String.valueOf(r)));
    }

    public static void exigirPropietario(HttpServletRequest request, Integer idUsuario) {
        Integer idSesion = idUsuario(request);
        if (idSesion == null || idUsuario == null || !idSesion.equals(idUsuario)) {
            throw new AccesoDenegadoException();
        }
    }
}
