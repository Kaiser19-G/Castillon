package com.castillon.sistema.service;

import com.castillon.sistema.domain.Cargo;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.CargoRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CargoService {
    private final CargoRepository repository;

    public CargoService(CargoRepository repository) {
        this.repository = repository;
    }


    public List<Cargo> findAll() {
        return repository.findAll();
    }

    public Page<Cargo> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Cargo findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cargo", id));
    }

    @Transactional
    public Cargo create(Cargo entity) {
        entity.setIdCargo(null);
        return repository.save(entity);
    }

    @Transactional
    public Cargo update(Integer id, Cargo entity) {
        findById(id);
        entity.setIdCargo(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
