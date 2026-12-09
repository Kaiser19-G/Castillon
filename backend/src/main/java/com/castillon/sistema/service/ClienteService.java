package com.castillon.sistema.service;

import com.castillon.sistema.domain.Cliente;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.ClienteRepository;
import com.castillon.sistema.repository.EmpresaRepository;
import com.castillon.sistema.repository.PersonaRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ClienteService {
    private final ClienteRepository repository;
    private final EmpresaRepository empresaRepository;
    private final PersonaRepository personaRepository;

    public ClienteService(ClienteRepository repository, EmpresaRepository empresaRepository, PersonaRepository personaRepository) {
        this.repository = repository;
        this.empresaRepository = empresaRepository;
        this.personaRepository = personaRepository;
    }

    private void validateReferences(Cliente entity) {
        if (entity.getIdEmpresa() != null && !empresaRepository.existsById(entity.getIdEmpresa())) {
            throw new InvalidReferenceException("EMPRESA", entity.getIdEmpresa());
        }
        if (entity.getIdPersona() != null && !personaRepository.existsById(entity.getIdPersona())) {
            throw new InvalidReferenceException("PERSONA", entity.getIdPersona());
        }
    }

    public List<Cliente> findAll() {
        return repository.findAll();
    }

    public Page<Cliente> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Cliente findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cliente", id));
    }

    @Transactional
    public Cliente create(Cliente entity) {
        validateReferences(entity);
        entity.setIdCliente(null);
        return repository.save(entity);
    }

    @Transactional
    public Cliente update(Integer id, Cliente entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdCliente(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
