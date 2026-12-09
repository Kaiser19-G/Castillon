package com.castillon.sistema.service;

import com.castillon.sistema.domain.Categoria;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.CategoriaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CategoriaService {
    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }


    public List<Categoria> findAll() {
        return repository.findAll();
    }

    public Page<Categoria> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Categoria findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Categoria", id));
    }

    @Transactional
    public Categoria create(Categoria entity) {
        entity.setIdCategoria(null);
        return repository.save(entity);
    }

    @Transactional
    public Categoria update(Integer id, Categoria entity) {
        findById(id);
        entity.setIdCategoria(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
