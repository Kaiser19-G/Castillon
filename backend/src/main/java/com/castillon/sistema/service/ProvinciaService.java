package com.castillon.sistema.service;

import com.castillon.sistema.domain.Provincia;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.DepartamentoRepository;
import com.castillon.sistema.repository.ProvinciaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ProvinciaService {
    private final ProvinciaRepository repository;
    private final DepartamentoRepository departamentoRepository;

    public ProvinciaService(ProvinciaRepository repository, DepartamentoRepository departamentoRepository) {
        this.repository = repository;
        this.departamentoRepository = departamentoRepository;
    }

    private void validateReferences(Provincia entity) {
        if (entity.getIdDepartamento() != null && !departamentoRepository.existsById(entity.getIdDepartamento())) {
            throw new InvalidReferenceException("DEPARTAMENTO", entity.getIdDepartamento());
        }
    }

    public List<Provincia> findAll() {
        return repository.findAll();
    }

    public Page<Provincia> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Provincia findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Provincia", id));
    }

    @Transactional
    public Provincia create(Provincia entity) {
        validateReferences(entity);
        entity.setIdProvincia(null);
        return repository.save(entity);
    }

    @Transactional
    public Provincia update(Integer id, Provincia entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdProvincia(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
