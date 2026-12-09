package com.castillon.sistema.security;

import com.castillon.sistema.domain.TipoUsuario;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

public final class RoleMapper {

    private RoleMapper() {
    }

    public static List<String> from(TipoUsuario tipo) {
        String nombre = tipo == null || tipo.getNomusuario() == null ? "Usuario" : tipo.getNomusuario();
        String normalized = Normalizer.normalize(nombre, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toUpperCase(Locale.ROOT)
                .replaceAll("[^A-Z0-9]+", "_")
                .replaceAll("_+", "_")
                .replaceAll("^_|_$", "");
        if (normalized.contains("ADMIN")) {
            return List.of("ROLE_ADMIN", "ROLE_USER");
        }
        String specific = "ROLE_" + normalized;
        return specific.equals("ROLE_USUARIO") ? List.of("ROLE_USER") : List.of(specific, "ROLE_USER");
    }

    public static List<GrantedAuthority> authorities(List<String> roles) {
        return roles.stream().map(SimpleGrantedAuthority::new).map(GrantedAuthority.class::cast).toList();
    }

    public static boolean isHashed(String value) {
        return value != null && (value.startsWith("$2a$") || value.startsWith("$2b$") || value.startsWith("$2y$"));
    }
}
