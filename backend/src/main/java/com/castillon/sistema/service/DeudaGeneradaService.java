package com.castillon.sistema.service;

import com.castillon.sistema.domain.DeudaGenerada;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.DeudaGeneradaRepository;
import com.castillon.sistema.repository.VentasRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DeudaGeneradaService {
    private final DeudaGeneradaRepository repository;
    private final VentasRepository ventasRepository;

    public DeudaGeneradaService(DeudaGeneradaRepository repository, VentasRepository ventasRepository) {
        this.repository = repository;
        this.ventasRepository = ventasRepository;
    }

    private void validateReferences(DeudaGenerada entity) {
        if (entity.getIdVentas() != null && !ventasRepository.existsById(entity.getIdVentas())) {
            throw new InvalidReferenceException("VENTAS", entity.getIdVentas());
        }
    }

    public List<DeudaGenerada> findAll() {
        return repository.findAll();
    }

    public Page<DeudaGenerada> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public DeudaGenerada findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("DeudaGenerada", id));
    }

    @Transactional
    public DeudaGenerada create(DeudaGenerada entity) {
        validateReferences(entity);
        entity.setIdDeudaGenerada(null);
        return repository.save(entity);
    }

    @Transactional
    public DeudaGenerada update(Integer id, DeudaGenerada entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdDeudaGenerada(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
