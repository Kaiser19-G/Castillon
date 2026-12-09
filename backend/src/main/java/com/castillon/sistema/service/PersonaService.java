package com.castillon.sistema.service;

import com.castillon.sistema.domain.Persona;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.DistritoRepository;
import com.castillon.sistema.repository.PersonaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PersonaService {
    private final PersonaRepository repository;
    private final DistritoRepository distritoRepository;

    public PersonaService(PersonaRepository repository, DistritoRepository distritoRepository) {
        this.repository = repository;
        this.distritoRepository = distritoRepository;
    }

    private void validateReferences(Persona entity) {
        if (entity.getIdDistrito() != null && !distritoRepository.existsById(entity.getIdDistrito())) {
            throw new InvalidReferenceException("DISTRITO", entity.getIdDistrito());
        }
    }

    public List<Persona> findAll() {
        return repository.findAll();
    }

    public Page<Persona> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Persona findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Persona", id));
    }

    @Transactional
    public Persona create(Persona entity) {
        validateReferences(entity);
        entity.setIdPersona(null);
        return repository.save(entity);
    }

    @Transactional
    public Persona update(Integer id, Persona entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdPersona(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
