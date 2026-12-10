package com.castillon.sistema.service;

import com.castillon.sistema.domain.DetallePedido;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.AreaRepository;
import com.castillon.sistema.repository.DetallePedidoRepository;
import com.castillon.sistema.repository.PedidosRepository;
import com.castillon.sistema.repository.ProductoRepository;
import com.castillon.sistema.repository.UsuarioRepository;
import com.castillon.sistema.domain.Producto;
import com.castillon.sistema.security.UsuarioActual;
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
    private final VentasService ventasService;
    private final UsuarioActual usuarioActual;

    public DetallePedidoService(DetallePedidoRepository repository, PedidosRepository pedidosRepository, AreaRepository areaRepository, ProductoRepository productoRepository, UsuarioRepository usuarioRepository,
                                VentasService ventasService, UsuarioActual usuarioActual) {
        this.ventasService = ventasService;
        this.usuarioActual = usuarioActual;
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
        completarDatos(entity);
        validateReferences(entity);
        entity.setIdDetallePedido(null);
        DetallePedido guardado = repository.save(entity);
        ventasService.recalcularPorPedido(guardado.getIdPedido());
        return guardado;
    }

    @Transactional
    public DetallePedido update(Integer id, DetallePedido entity) {
        Integer pedidoAnterior = findById(id).getIdPedido();
        completarDatos(entity);
        validateReferences(entity);
        entity.setIdDetallePedido(id);
        DetallePedido guardado = repository.save(entity);
        ventasService.recalcularPorPedido(guardado.getIdPedido());
        if (pedidoAnterior != null && !pedidoAnterior.equals(guardado.getIdPedido())) {
            ventasService.recalcularPorPedido(pedidoAnterior);
        }
        return guardado;
    }

    @Transactional
    public void delete(Integer id) {
        DetallePedido detalle = findById(id);
        Integer idPedido = detalle.getIdPedido();
        repository.delete(detalle);
        repository.flush();
        ventasService.recalcularPorPedido(idPedido);
    }

    /** Pedido, producto y cantidad obligatorios; el precio sale del producto si no se escribe. */
    private void completarDatos(DetallePedido d) {
        if (d.getIdPedido() == null) throw new IllegalArgumentException("Elige el pedido");
        if (d.getIdProducto() == null) throw new IllegalArgumentException("Elige el producto");
        if (d.getCantidad() == null || d.getCantidad() < 1) throw new IllegalArgumentException("La cantidad debe ser 1 o más");
        if (d.getPrecio() == null) {
            Producto producto = productoRepository.findById(d.getIdProducto())
                    .orElseThrow(() -> new InvalidReferenceException("PRODUCTO", d.getIdProducto()));
            d.setPrecio(producto.getPrecio());
        }
        if (d.getPrecio() == null || d.getPrecio().signum() < 0) throw new IllegalArgumentException("El precio no es válido");
        if (d.getIdUsuario() == null) d.setIdUsuario(usuarioActual.id());
        if (d.getEstado() == null || d.getEstado().isBlank()) d.setEstado("1");
    }
}
