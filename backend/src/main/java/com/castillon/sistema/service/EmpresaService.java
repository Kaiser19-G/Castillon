package com.castillon.sistema.service;

import com.castillon.sistema.domain.Empresa;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.EmpresaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class EmpresaService {
    private final EmpresaRepository repository;

    public EmpresaService(EmpresaRepository repository) {
        this.repository = repository;
    }


    public List<Empresa> findAll() {
        return repository.findAll();
    }

    public Page<Empresa> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Empresa findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Empresa", id));
    }

    @Transactional
    public Empresa create(Empresa entity) {
        entity.setIdEmpresa(null);
        return repository.save(entity);
    }

    @Transactional
    public Empresa update(Integer id, Empresa entity) {
        findById(id);
        entity.setIdEmpresa(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
