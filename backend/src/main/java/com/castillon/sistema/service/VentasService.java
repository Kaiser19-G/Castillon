package com.castillon.sistema.service;

import com.castillon.sistema.domain.Ventas;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.ClienteRepository;
import com.castillon.sistema.repository.MetodoPagoRepository;
import com.castillon.sistema.repository.PedidosRepository;
import com.castillon.sistema.repository.UsuarioRepository;
import com.castillon.sistema.repository.VentasRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class VentasService {
    private final VentasRepository repository;
    private final ClienteRepository clienteRepository;
    private final MetodoPagoRepository metodoPagoRepository;
    private final PedidosRepository pedidosRepository;
    private final UsuarioRepository usuarioRepository;

    public VentasService(VentasRepository repository, ClienteRepository clienteRepository, MetodoPagoRepository metodoPagoRepository, PedidosRepository pedidosRepository, UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
        this.metodoPagoRepository = metodoPagoRepository;
        this.pedidosRepository = pedidosRepository;
        this.usuarioRepository = usuarioRepository;
    }

    private void validateReferences(Ventas entity) {
        if (entity.getIdCliente() != null && !clienteRepository.existsById(entity.getIdCliente())) {
            throw new InvalidReferenceException("CLIENTE", entity.getIdCliente());
        }
        if (entity.getIdMetodoPago() != null && !metodoPagoRepository.existsById(entity.getIdMetodoPago())) {
            throw new InvalidReferenceException("METODO_PAGO", entity.getIdMetodoPago());
        }
        if (entity.getIdPedido() != null && !pedidosRepository.existsById(entity.getIdPedido())) {
            throw new InvalidReferenceException("PEDIDOS", entity.getIdPedido());
        }
        if (entity.getIdUsuario() != null && !usuarioRepository.existsById(entity.getIdUsuario())) {
            throw new InvalidReferenceException("USUARIO", entity.getIdUsuario());
        }
    }

    public List<Ventas> findAll() {
        return repository.findAll();
    }

    public Page<Ventas> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Ventas findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ventas", id));
    }

    @Transactional
    public Ventas create(Ventas entity) {
        validateReferences(entity);
        entity.setIdVentas(null);
        return repository.save(entity);
    }

    @Transactional
    public Ventas update(Integer id, Ventas entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdVentas(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
