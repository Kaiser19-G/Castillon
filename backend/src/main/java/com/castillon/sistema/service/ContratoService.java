package com.castillon.sistema.service;

import com.castillon.sistema.domain.Contrato;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.ContratoRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ContratoService {
    private final ContratoRepository repository;

    public ContratoService(ContratoRepository repository) {
        this.repository = repository;
    }


    public List<Contrato> findAll() {
        return repository.findAll();
    }

    public Page<Contrato> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Contrato findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Contrato", id));
    }

    @Transactional
    public Contrato create(Contrato entity) {
        entity.setIdContrato(null);
        return repository.save(entity);
    }

    @Transactional
    public Contrato update(Integer id, Contrato entity) {
        findById(id);
        entity.setIdContrato(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
