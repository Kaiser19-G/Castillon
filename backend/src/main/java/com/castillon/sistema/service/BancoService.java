package com.castillon.sistema.service;

import com.castillon.sistema.domain.Banco;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.BancoRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BancoService {
    private final BancoRepository repository;

    public BancoService(BancoRepository repository) {
        this.repository = repository;
    }


    public List<Banco> findAll() {
        return repository.findAll();
    }

    public Page<Banco> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Banco findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Banco", id));
    }

    @Transactional
    public Banco create(Banco entity) {
        entity.setIdBanco(null);
        return repository.save(entity);
    }

    @Transactional
    public Banco update(Integer id, Banco entity) {
        findById(id);
        entity.setIdBanco(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
