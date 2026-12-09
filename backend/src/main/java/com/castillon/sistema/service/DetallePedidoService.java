package com.castillon.sistema.service;

import com.castillon.sistema.domain.DetallePedido;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.AreaRepository;
import com.castillon.sistema.repository.DetallePedidoRepository;
import com.castillon.sistema.repository.PedidosRepository;
import com.castillon.sistema.repository.ProductoRepository;
import com.castillon.sistema.repository.UsuarioRepository;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DetallePedidoService {
    private final DetallePedidoRepository repository;
    private final PedidosRepository pedidosRepository;
    private final AreaRepository areaRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public DetallePedidoService(DetallePedidoRepository repository, PedidosRepository pedidosRepository, AreaRepository areaRepository, ProductoRepository productoRepository, UsuarioRepository usuarioRepository) {
        this.repository = repository;
        this.pedidosRepository = pedidosRepository;
        this.areaRepository = areaRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    private void validateReferences(DetallePedido entity) {
        if (entity.getIdPedido() != null && !pedidosRepository.existsById(entity.getIdPedido())) {
            throw new InvalidReferenceException("PEDIDOS", entity.getIdPedido());
        }
        if (entity.getIdArea() != null && !areaRepository.existsById(entity.getIdArea())) {
            throw new InvalidReferenceException("AREA", entity.getIdArea());
        }
        if (entity.getIdProducto() != null && !productoRepository.existsById(entity.getIdProducto())) {
            throw new InvalidReferenceException("PRODUCTO", entity.getIdProducto());
        }
        if (entity.getIdUsuario() != null && !usuarioRepository.existsById(entity.getIdUsuario())) {
            throw new InvalidReferenceException("USUARIO", entity.getIdUsuario());
        }
    }

    public List<DetallePedido> findAll() {
        return repository.findAll();
    }

    public Page<DetallePedido> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    public DetallePedido findById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new ResourceNotFoundException("DetallePedido", id));
    }

    @Transactional
    public DetallePedido create(DetallePedido entity) {
        validateReferences(entity);
        entity.setIdDetallePedido(null);
        return repository.save(entity);
    }

    @Transactional
    public DetallePedido update(Integer id, DetallePedido entity) {
        findById(id);
        validateReferences(entity);
        entity.setIdDetallePedido(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }
}
