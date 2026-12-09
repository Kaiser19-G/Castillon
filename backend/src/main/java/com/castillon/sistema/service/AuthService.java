package com.castillon.sistema.service;

import com.castillon.sistema.common.AuthRequest;
import com.castillon.sistema.common.AuthResponse;
import com.castillon.sistema.common.ChangePasswordRequest;
import com.castillon.sistema.common.MeResponse;
import com.castillon.sistema.domain.TipoUsuario;
import com.castillon.sistema.domain.Usuario;
import com.castillon.sistema.repository.TipoUsuarioRepository;
import com.castillon.sistema.repository.UsuarioRepository;
import com.castillon.sistema.security.JwtService;
import com.castillon.sistema.security.PlainTextPasswordEncoder;
import com.castillon.sistema.security.RoleMapper;
import java.util.List;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UsuarioRepository usuarioRepository;
    private final TipoUsuarioRepository tipoUsuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthenticationManager authenticationManager,
                       JwtService jwtService,
                       UsuarioRepository usuarioRepository,
                       TipoUsuarioRepository tipoUsuarioRepository,
                       PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.usuarioRepository = usuarioRepository;
        this.tipoUsuarioRepository = tipoUsuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.logeo(), request.clave()));
        Usuario usuario = findByLogeo(request.logeo());
        List<String> roles = RoleMapper.from(tipo(usuario));
        return new AuthResponse(jwtService.generateToken(usuario.getLogeo(), roles), toMe(usuario));
    }

    public MeResponse me(String logeo) {
        return toMe(findByLogeo(logeo));
    }

    @Transactional
    public void changePassword(String logeo, ChangePasswordRequest request) {
        Usuario usuario = findByLogeo(logeo);
        if (!passwordEncoder.matches(request.actual(), usuario.getClave())) {
            throw new BadCredentialsException("La clave actual no es correcta");
        }
        if (request.nueva() == null || request.nueva().isBlank()
                || request.nueva().trim().length() > PlainTextPasswordEncoder.MAX_LENGTH) {
            throw new IllegalArgumentException("La clave nueva debe tener entre 1 y 5 caracteres");
        }
        usuario.setClave(passwordEncoder.encode(request.nueva()));
        usuarioRepository.save(usuario);
    }

    private Usuario findByLogeo(String logeo) {
        return usuarioRepository.findByLogeo(logeo)
                .orElseThrow(() -> new BadCredentialsException("Credenciales inválidas"));
    }

    private TipoUsuario tipo(Usuario usuario) {
        return usuario.getIdTipoUsuario() == null ? null
                : tipoUsuarioRepository.findById(usuario.getIdTipoUsuario()).orElse(null);
    }

    private MeResponse toMe(Usuario usuario) {
        TipoUsuario tipo = tipo(usuario);
        return new MeResponse(
                usuario.getIdUsuario(),
                usuario.getLogeo(),
                tipo == null ? "Sin tipo" : tipo.getNomusuario(),
                RoleMapper.from(tipo),
                usuario.getFotoUrl()
        );
    }
}
