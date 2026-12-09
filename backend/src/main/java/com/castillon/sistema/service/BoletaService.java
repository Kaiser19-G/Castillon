package com.castillon.sistema.service;

import com.castillon.sistema.domain.Boleta;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.BoletaRepository;
import com.castillon.sistema.repository.VentasRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class BoletaService {
    private final BoletaRepository repository;
    private final VentasRepository ventasRepository;

    public BoletaService(BoletaRepository repository, VentasRepository ventasRepository) {
        this.repository = repository;
        this.ventasRepository = ventasRepository;
    }

    private void validateReferences(Boleta entity) {
        if (entity.getIdVentas() != null && !ventasRepository.existsById(entity.getIdVentas())) {
            throw new InvalidReferenceException("VENTAS", entity.getIdVentas());
        }
    }

    public List<Boleta> findAll() {
        return repository.findAll();
    }

    public Page<Boleta> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Boleta findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Boleta", id));
    }

    @Transactional
    public Boleta create(Boleta entity) {
        validateReferences(entity);
        entity.setIdBoleta(null);
        return repository.save(entity);
    }

    @Transactional
    public Boleta update(Integer id, Boleta entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdBoleta(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
