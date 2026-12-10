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

    /** DNI: 8 digitos y sin repetir. Solo se exige el formato si el DNI es nuevo o cambio (hay datos antiguos). */
    private void validateDni(Persona entity, Persona actual) {
        String dni = entity.getDni() == null ? null : entity.getDni().trim();
        entity.setDni(dni == null || dni.isEmpty() ? null : dni);
        if (entity.getDni() == null) return;
        boolean cambio = actual == null || actual.getDni() == null || !entity.getDni().equals(actual.getDni().trim());
        if (cambio && !entity.getDni().matches("\\d{8}")) {
            throw new IllegalArgumentException("El DNI debe tener exactamente 8 dígitos");
        }
        boolean repetido = actual == null
                ? repository.existsByDni(entity.getDni())
                : repository.existsByDniAndIdPersonaNot(entity.getDni(), actual.getIdPersona());
        if (repetido) {
            throw new IllegalArgumentException("Ya existe una persona registrada con el DNI " + entity.getDni());
        }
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
        validateDni(entity, null);
        if (entity.getEstado() == null || entity.getEstado().isBlank()) entity.setEstado("1");
        entity.setIdPersona(null);
        return repository.save(entity);
    }

    @Transactional
    public Persona update(Integer id, Persona entity) {
        Persona actual = findById(id);
        validateReferences(entity);
        validateDni(entity, actual);
        entity.setIdPersona(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
