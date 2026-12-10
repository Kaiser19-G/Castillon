package com.castillon.sistema.service;

import com.castillon.sistema.domain.Pedidos;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.MesasRepository;
import com.castillon.sistema.repository.PedidosRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class PedidosService {
    private final PedidosRepository repository;
    private final MesasRepository mesasRepository;

    public PedidosService(PedidosRepository repository, MesasRepository mesasRepository) {
        this.repository = repository;
        this.mesasRepository = mesasRepository;
    }

    private void validateReferences(Pedidos entity) {
        if (entity.getIdMesa() != null && !mesasRepository.existsById(entity.getIdMesa())) {
            throw new InvalidReferenceException("MESAS", entity.getIdMesa());
        }
    }

    public List<Pedidos> findAll() {
        return repository.findAll();
    }

    public Page<Pedidos> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Pedidos findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pedidos", id));
    }

    @Transactional
    public Pedidos create(Pedidos entity) {
        if (entity.getIdMesa() == null) throw new IllegalArgumentException("Elige la mesa del pedido");
        if (entity.getFecha() == null) entity.setFecha(java.time.LocalDate.now());
        if (entity.getEstado() == null || entity.getEstado().isBlank()) entity.setEstado("1");
        validateReferences(entity);
        entity.setIdPedido(null);
        return repository.save(entity);
    }

    @Transactional
    public Pedidos update(Integer id, Pedidos entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdPedido(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
