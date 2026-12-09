package com.castillon.sistema.service;

import com.castillon.sistema.domain.Mesas;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.MesasRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class MesasService {
    private final MesasRepository repository;

    public MesasService(MesasRepository repository) {
        this.repository = repository;
    }


    public List<Mesas> findAll() {
        return repository.findAll();
    }

    public Page<Mesas> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Mesas findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Mesas", id));
    }

    @Transactional
    public Mesas create(Mesas entity) {
        entity.setIdMesa(null);
        return repository.save(entity);
    }

    @Transactional
    public Mesas update(Integer id, Mesas entity) {
        findById(id);
        entity.setIdMesa(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
