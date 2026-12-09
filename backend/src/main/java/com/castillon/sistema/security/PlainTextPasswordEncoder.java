package com.castillon.sistema.security;

import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * La columna USUARIO.CLAVE de la base original es char(5): no admite un hash BCrypt (60 caracteres).
 * Como la base no se modifica, la clave se compara en texto plano.
 * char(5) rellena con espacios a la derecha, por eso se recorta antes de comparar.
 */
public class PlainTextPasswordEncoder implements PasswordEncoder {

    public static final int MAX_LENGTH = 5;

    @Override
    public String encode(CharSequence rawPassword) {
        return rawPassword == null ? null : rawPassword.toString().trim();
    }

    @Override
    public boolean matches(CharSequence rawPassword, String storedPassword) {
        if (rawPassword == null || storedPassword == null) {
            return false;
        }
        return rawPassword.toString().trim().equals(storedPassword.trim());
    }
}
