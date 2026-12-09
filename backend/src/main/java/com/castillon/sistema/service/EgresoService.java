package com.castillon.sistema.service;

import com.castillon.sistema.domain.Egreso;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.EgresoRepository;
import com.castillon.sistema.repository.VentasRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class EgresoService {
    private final EgresoRepository repository;
    private final VentasRepository ventasRepository;

    public EgresoService(EgresoRepository repository, VentasRepository ventasRepository) {
        this.repository = repository;
        this.ventasRepository = ventasRepository;
    }

    private void validateReferences(Egreso entity) {
        if (entity.getIdVentas() != null && !ventasRepository.existsById(entity.getIdVentas())) {
            throw new InvalidReferenceException("VENTAS", entity.getIdVentas());
        }
    }

    public List<Egreso> findAll() {
        return repository.findAll();
    }

    public Page<Egreso> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Egreso findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Egreso", id));
    }

    @Transactional
    public Egreso create(Egreso entity) {
        validateReferences(entity);
        entity.setIdEgreso(null);
        return repository.save(entity);
    }

    @Transactional
    public Egreso update(Integer id, Egreso entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdEgreso(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
