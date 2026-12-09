package com.castillon.sistema.service;

import com.castillon.sistema.domain.Area;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.AreaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AreaService {
    private final AreaRepository repository;

    public AreaService(AreaRepository repository) {
        this.repository = repository;
    }


    public List<Area> findAll() {
        return repository.findAll();
    }

    public Page<Area> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Area findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Area", id));
    }

    @Transactional
    public Area create(Area entity) {
        entity.setIdArea(null);
        return repository.save(entity);
    }

    @Transactional
    public Area update(Integer id, Area entity) {
        findById(id);
        entity.setIdArea(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
