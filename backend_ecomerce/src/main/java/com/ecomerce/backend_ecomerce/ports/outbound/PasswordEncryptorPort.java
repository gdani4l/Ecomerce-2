package com.ecomerce.backend_ecomerce.ports.outbound;

public interface PasswordEncryptorPort {
    String encripter(String password);
    boolean verificar(String passwordPlano, String passwordEncriptado);
}