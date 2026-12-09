package com.castillon.sistema.service;

import com.castillon.sistema.domain.MetodoPago;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.MetodoPagoRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class MetodoPagoService {
    private final MetodoPagoRepository repository;

    public MetodoPagoService(MetodoPagoRepository repository) {
        this.repository = repository;
    }


    public List<MetodoPago> findAll() {
        return repository.findAll();
    }

    public Page<MetodoPago> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public MetodoPago findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("MetodoPago", id));
    }

    @Transactional
    public MetodoPago create(MetodoPago entity) {
        entity.setIdMetodoPago(null);
        return repository.save(entity);
    }

    @Transactional
    public MetodoPago update(Integer id, MetodoPago entity) {
        findById(id);
        entity.setIdMetodoPago(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
