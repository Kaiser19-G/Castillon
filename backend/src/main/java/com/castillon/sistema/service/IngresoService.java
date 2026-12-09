package com.castillon.sistema.service;

import com.castillon.sistema.domain.Ingreso;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.BancoRepository;
import com.castillon.sistema.repository.DeudaGeneradaRepository;
import com.castillon.sistema.repository.IngresoRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class IngresoService {
    private final IngresoRepository repository;
    private final DeudaGeneradaRepository deudaGeneradaRepository;
    private final BancoRepository bancoRepository;

    public IngresoService(IngresoRepository repository, DeudaGeneradaRepository deudaGeneradaRepository, BancoRepository bancoRepository) {
        this.repository = repository;
        this.deudaGeneradaRepository = deudaGeneradaRepository;
        this.bancoRepository = bancoRepository;
    }

    private void validateReferences(Ingreso entity) {
        if (entity.getIdDeudaGenerada() != null && !deudaGeneradaRepository.existsById(entity.getIdDeudaGenerada())) {
            throw new InvalidReferenceException("DEUDA_GENERADA", entity.getIdDeudaGenerada());
        }
        if (entity.getIdBanco() != null && !bancoRepository.existsById(entity.getIdBanco())) {
            throw new InvalidReferenceException("BANCO", entity.getIdBanco());
        }
    }

    public List<Ingreso> findAll() {
        return repository.findAll();
    }

    public Page<Ingreso> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Ingreso findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ingreso", id));
    }

    @Transactional
    public Ingreso create(Ingreso entity) {
        validateReferences(entity);
        entity.setIdIngreso(null);
        return repository.save(entity);
    }

    @Transactional
    public Ingreso update(Integer id, Ingreso entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdIngreso(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
