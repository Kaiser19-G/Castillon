package com.castillon.sistema.service;

import com.castillon.sistema.domain.Usuario;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.EmpleadoRepository;
import com.castillon.sistema.repository.TipoUsuarioRepository;
import com.castillon.sistema.repository.UsuarioRepository;
import com.castillon.sistema.security.PlainTextPasswordEncoder;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class UsuarioService {
    private final UsuarioRepository repository;
    private final EmpleadoRepository empleadoRepository;
    private final TipoUsuarioRepository tipoUsuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, EmpleadoRepository empleadoRepository,
                          TipoUsuarioRepository tipoUsuarioRepository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.empleadoRepository = empleadoRepository;
        this.tipoUsuarioRepository = tipoUsuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    private void validateReferences(Usuario entity) {
        if (entity.getIdEmpleado() != null && !empleadoRepository.existsById(entity.getIdEmpleado())) {
            throw new InvalidReferenceException("EMPLEADO", entity.getIdEmpleado());
        }
        if (entity.getIdTipoUsuario() != null && !tipoUsuarioRepository.existsById(entity.getIdTipoUsuario())) {
            throw new InvalidReferenceException("TIPO_USUARIO", entity.getIdTipoUsuario());
        }
    }

    public List<Usuario> findAll() {
        return repository.findAll();
    }

    public Page<Usuario> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Usuario findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Usuario", id));
    }

    @Transactional
    public Usuario create(Usuario entity) {
        validateReferences(entity);
        entity.setIdUsuario(null);
        entity.setClave(encodeClave(entity.getClave(), true));
        return repository.save(entity);
    }

    @Transactional
    public Usuario update(Integer id, Usuario entity) {
        Usuario existing = findById(id);
        validateReferences(entity);
        entity.setIdUsuario(id);
        String encoded = encodeClave(entity.getClave(), false);
        entity.setClave(encoded == null ? existing.getClave() : encoded);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }

    private String encodeClave(String clave, boolean create) {
        if (clave == null || clave.isBlank()) {
            return create ? passwordEncoder.encode("12345") : null;
        }
        if (clave.trim().length() > PlainTextPasswordEncoder.MAX_LENGTH) {
            throw new IllegalArgumentException("La clave no puede tener más de 5 caracteres");
        }
        return passwordEncoder.encode(clave);
    }
}
