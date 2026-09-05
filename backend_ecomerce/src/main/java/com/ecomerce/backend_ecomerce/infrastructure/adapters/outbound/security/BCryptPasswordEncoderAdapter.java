package com.ecomerce.backend_ecomerce.infrastructure.adapters.outbound.security;

import com.ecomerce.backend_ecomerce.ports.outbound.PasswordEncryptorPort;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordEncoderAdapter implements PasswordEncryptorPort {

    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public BCryptPasswordEncoderAdapter() {
        this.bCryptPasswordEncoder = new BCryptPasswordEncoder();
    }

    @Override
    public String encripter(String password) {
        return bCryptPasswordEncoder.encode(password);
    }

    @Override
    public boolean verificar(String passwordPlano, String passwordEncriptado) {
        return bCryptPasswordEncoder.matches(passwordPlano, passwordEncriptado);
    }
}