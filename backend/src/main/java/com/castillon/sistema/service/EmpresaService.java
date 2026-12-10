package com.castillon.sistema.service;

import com.castillon.sistema.domain.Empresa;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.EmpresaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class EmpresaService {
    private final EmpresaRepository repository;

    public EmpresaService(EmpresaRepository repository) {
        this.repository = repository;
    }


    public List<Empresa> findAll() {
        return repository.findAll();
    }

    public Page<Empresa> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Empresa findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Empresa", id));
    }

    @Transactional
    public Empresa create(Empresa entity) {
        validateRuc(entity, null);
        if (entity.getEstado() == null || entity.getEstado().isBlank()) entity.setEstado("1");
        entity.setIdEmpresa(null);
        return repository.save(entity);
    }

    @Transactional
    public Empresa update(Integer id, Empresa entity) {
        Empresa actual = findById(id);
        validateRuc(entity, actual);
        entity.setIdEmpresa(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }

    /** RUC: 11 digitos y sin repetir. Solo se exige el formato si el RUC es nuevo o cambio (hay datos antiguos). */
    private void validateRuc(Empresa entity, Empresa actual) {
        String ruc = entity.getRuc() == null ? null : entity.getRuc().trim();
        entity.setRuc(ruc == null || ruc.isEmpty() ? null : ruc);
        if (entity.getRuc() == null) return;
        boolean cambio = actual == null || actual.getRuc() == null || !entity.getRuc().equals(actual.getRuc().trim());
        if (cambio && !entity.getRuc().matches("\\d{11}")) {
            throw new IllegalArgumentException("El RUC debe tener exactamente 11 dígitos");
        }
        boolean repetido = actual == null
                ? repository.existsByRuc(entity.getRuc())
                : repository.existsByRucAndIdEmpresaNot(entity.getRuc(), actual.getIdEmpresa());
        if (repetido) {
            throw new IllegalArgumentException("Ya existe una empresa registrada con el RUC " + entity.getRuc());
        }
    }
}
