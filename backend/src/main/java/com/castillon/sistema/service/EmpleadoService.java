package com.castillon.sistema.service;

import com.castillon.sistema.domain.Empleado;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.CargoRepository;
import com.castillon.sistema.repository.ContratoRepository;
import com.castillon.sistema.repository.EmpleadoRepository;
import com.castillon.sistema.repository.PersonaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class EmpleadoService {
    private final EmpleadoRepository repository;
    private final PersonaRepository personaRepository;
    private final CargoRepository cargoRepository;
    private final ContratoRepository contratoRepository;

    public EmpleadoService(EmpleadoRepository repository, PersonaRepository personaRepository, CargoRepository cargoRepository, ContratoRepository contratoRepository) {
        this.repository = repository;
        this.personaRepository = personaRepository;
        this.cargoRepository = cargoRepository;
        this.contratoRepository = contratoRepository;
    }

    private void validateReferences(Empleado entity) {
        if (entity.getIdPersona() != null && !personaRepository.existsById(entity.getIdPersona())) {
            throw new InvalidReferenceException("PERSONA", entity.getIdPersona());
        }
        if (entity.getIdCargo() != null && !cargoRepository.existsById(entity.getIdCargo())) {
            throw new InvalidReferenceException("CARGO", entity.getIdCargo());
        }
        if (entity.getIdContrato() != null && !contratoRepository.existsById(entity.getIdContrato())) {
            throw new InvalidReferenceException("CONTRATO", entity.getIdContrato());
        }
    }

    public List<Empleado> findAll() {
        return repository.findAll();
    }

    public Page<Empleado> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Empleado findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Empleado", id));
    }

    @Transactional
    public Empleado create(Empleado entity) {
        validateReferences(entity);
        entity.setIdEmpleado(null);
        return repository.save(entity);
    }

    @Transactional
    public Empleado update(Integer id, Empleado entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdEmpleado(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
