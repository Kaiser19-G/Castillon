package com.castillon.sistema.security;

import com.castillon.sistema.domain.Usuario;
import com.castillon.sistema.repository.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/** Devuelve el IDUSUARIO de quien hizo la peticion (segun el JWT). */
@Component
public class UsuarioActual {
    private final UsuarioRepository usuarioRepository;

    public UsuarioActual(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Integer id() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || auth.getName() == null) return null;
        return usuarioRepository.findByLogeo(auth.getName()).map(Usuario::getIdUsuario).orElse(null);
    }
}
