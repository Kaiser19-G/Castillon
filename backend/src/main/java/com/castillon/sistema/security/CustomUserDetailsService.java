package com.castillon.sistema.security;

import com.castillon.sistema.domain.TipoUsuario;
import com.castillon.sistema.domain.Usuario;
import com.castillon.sistema.repository.TipoUsuarioRepository;
import com.castillon.sistema.repository.UsuarioRepository;
import java.util.List;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;
    private final TipoUsuarioRepository tipoUsuarioRepository;

    public CustomUserDetailsService(UsuarioRepository usuarioRepository,
                                    TipoUsuarioRepository tipoUsuarioRepository) {
        this.usuarioRepository = usuarioRepository;
        this.tipoUsuarioRepository = tipoUsuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepository.findByLogeo(username)
                .orElseThrow(() -> new UsernameNotFoundException("Credenciales inválidas"));
        boolean enabled = "1".equals(usuario.getEstado());
        if (!enabled) {
            throw new DisabledException("Usuario inactivo");
        }
        TipoUsuario tipo = usuario.getIdTipoUsuario() == null ? null
                : tipoUsuarioRepository.findById(usuario.getIdTipoUsuario()).orElse(null);
        List<String> roles = RoleMapper.from(tipo);
        return User.withUsername(usuario.getLogeo())
                .password(usuario.getClave() == null ? "" : usuario.getClave())
                .authorities(RoleMapper.authorities(roles))
                .disabled(!enabled)
                .build();
    }
}
