package com.castillon.sistema.service;

import com.castillon.sistema.domain.Distrito;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.DistritoRepository;
import com.castillon.sistema.repository.ProvinciaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DistritoService {
    private final DistritoRepository repository;
    private final ProvinciaRepository provinciaRepository;

    public DistritoService(DistritoRepository repository, ProvinciaRepository provinciaRepository) {
        this.repository = repository;
        this.provinciaRepository = provinciaRepository;
    }

    private void validateReferences(Distrito entity) {
        if (entity.getIdProvincia() != null && !provinciaRepository.existsById(entity.getIdProvincia())) {
            throw new InvalidReferenceException("PROVINCIA", entity.getIdProvincia());
        }
    }

    public List<Distrito> findAll() {
        return repository.findAll();
    }

    public Page<Distrito> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Distrito findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Distrito", id));
    }

    @Transactional
    public Distrito create(Distrito entity) {
        validateReferences(entity);
        entity.setIdDistrito(null);
        return repository.save(entity);
    }

    @Transactional
    public Distrito update(Integer id, Distrito entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdDistrito(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
