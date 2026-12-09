package com.castillon.sistema.service;

import com.castillon.sistema.domain.TipoUsuario;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.TipoUsuarioRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class TipoUsuarioService {
    private final TipoUsuarioRepository repository;

    public TipoUsuarioService(TipoUsuarioRepository repository) {
        this.repository = repository;
    }


    public List<TipoUsuario> findAll() {
        return repository.findAll();
    }

    public Page<TipoUsuario> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public TipoUsuario findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("TipoUsuario", id));
    }

    @Transactional
    public TipoUsuario create(TipoUsuario entity) {
        entity.setIdTipoUsuario(null);
        return repository.save(entity);
    }

    @Transactional
    public TipoUsuario update(Integer id, TipoUsuario entity) {
        findById(id);
        entity.setIdTipoUsuario(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
