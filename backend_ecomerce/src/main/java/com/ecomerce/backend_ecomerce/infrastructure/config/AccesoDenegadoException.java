package com.ecomerce.backend_ecomerce.infrastructure.config;

public class AccesoDenegadoException extends RuntimeException {

    public AccesoDenegadoException() {
        super("No tienes permisos para esta acción.");
    }

    public AccesoDenegadoException(String mensaje) {
        super(mensaje);
    }
}
