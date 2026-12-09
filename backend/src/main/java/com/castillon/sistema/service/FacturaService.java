package com.castillon.sistema.service;

import com.castillon.sistema.domain.Factura;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.FacturaRepository;
import com.castillon.sistema.repository.VentasRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class FacturaService {
    private final FacturaRepository repository;
    private final VentasRepository ventasRepository;

    public FacturaService(FacturaRepository repository, VentasRepository ventasRepository) {
        this.repository = repository;
        this.ventasRepository = ventasRepository;
    }

    private void validateReferences(Factura entity) {
        if (entity.getIdVentas() != null && !ventasRepository.existsById(entity.getIdVentas())) {
            throw new InvalidReferenceException("VENTAS", entity.getIdVentas());
        }
    }

    public List<Factura> findAll() {
        return repository.findAll();
    }

    public Page<Factura> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Factura findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Factura", id));
    }

    @Transactional
    public Factura create(Factura entity) {
        validateReferences(entity);
        entity.setIdFactura(null);
        return repository.save(entity);
    }

    @Transactional
    public Factura update(Integer id, Factura entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdFactura(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
