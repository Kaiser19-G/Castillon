package com.castillon.sistema.config;

import com.castillon.sistema.domain.Usuario;
import com.castillon.sistema.repository.UsuarioRepository;
import com.castillon.sistema.security.RoleMapper;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class PasswordInitializer implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public PasswordInitializer(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        for (Usuario usuario : usuarioRepository.findAll()) {
            String clave = usuario.getClave();
            if (clave != null && !clave.isBlank() && !RoleMapper.isHashed(clave)) {
                usuario.setClave(passwordEncoder.encode("123456"));
                usuarioRepository.save(usuario);
            }
        }
    }
}
