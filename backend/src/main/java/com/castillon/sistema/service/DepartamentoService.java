package com.castillon.sistema.service;

import com.castillon.sistema.domain.Departamento;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.DepartamentoRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DepartamentoService {
    private final DepartamentoRepository repository;

    public DepartamentoService(DepartamentoRepository repository) {
        this.repository = repository;
    }


    public List<Departamento> findAll() {
        return repository.findAll();
    }

    public Page<Departamento> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Departamento findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Departamento", id));
    }

    @Transactional
    public Departamento create(Departamento entity) {
        entity.setIdDepartamento(null);
        return repository.save(entity);
    }

    @Transactional
    public Departamento update(Integer id, Departamento entity) {
        findById(id);
        entity.setIdDepartamento(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
