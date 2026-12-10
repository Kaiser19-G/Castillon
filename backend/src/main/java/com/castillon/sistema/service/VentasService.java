package com.castillon.sistema.service;

import com.castillon.sistema.domain.Ventas;
import com.castillon.sistema.exception.InvalidReferenceException;
import com.castillon.sistema.exception.ResourceNotFoundException;
import com.castillon.sistema.repository.ClienteRepository;
import com.castillon.sistema.repository.MetodoPagoRepository;
import com.castillon.sistema.repository.PedidosRepository;
import com.castillon.sistema.repository.UsuarioRepository;
import com.castillon.sistema.repository.VentasRepository;
import com.castillon.sistema.domain.DetallePedido;
import com.castillon.sistema.repository.DetallePedidoRepository;
import com.castillon.sistema.security.UsuarioActual;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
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
    private final DetallePedidoRepository detallePedidoRepository;
    private final UsuarioActual usuarioActual;

    /** Los precios de la carta NO incluyen IGV: se suma 18% (asi estan las ventas originales). */
    private static final BigDecimal TASA_IGV = new BigDecimal("0.18");
    /** MONTOTOTAL, DESCUENTO, SUBTOTOTAL e IGV son decimal(6,2) en CASTILLONV2. */
    private static final BigDecimal MAXIMO_DECIMAL_6_2 = new BigDecimal("9999.99");

    public VentasService(VentasRepository repository, ClienteRepository clienteRepository, MetodoPagoRepository metodoPagoRepository, PedidosRepository pedidosRepository, UsuarioRepository usuarioRepository,
                         DetallePedidoRepository detallePedidoRepository, UsuarioActual usuarioActual) {
        this.detallePedidoRepository = detallePedidoRepository;
        this.usuarioActual = usuarioActual;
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
        completarDatos(entity, null);
        validateReferences(entity);
        entity.setIdVentas(null);
        return repository.save(entity);
    }

    @Transactional
    public Ventas update(Integer id, Ventas entity) {
        findById(id);
        completarDatos(entity, id);
        validateReferences(entity);
        entity.setIdVentas(id);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Integer id) {
        repository.delete(findById(id));
    }

    /**
     * Reglas de negocio de una venta: los montos NO se escriben a mano, salen
     * de las lineas de DETALLE_PEDIDO del pedido.
     * Mismo criterio que las ventas originales de CASTILLONV2:
     *   MONTOTOTAL = suma(CANTIDAD * PRECIO)
     *   SUBTOTOTAL = MONTOTOTAL - DESCUENTO
     *   IGV        = SUBTOTOTAL * 18%
     *   TOTALPAGAR = SUBTOTOTAL + IGV
     */
    private void completarDatos(Ventas v, Integer idVentaActual) {
        if (v.getIdCliente() == null) throw new IllegalArgumentException("Elige el cliente de la venta");
        if (v.getIdPedido() == null) throw new IllegalArgumentException("Elige el pedido que se está cobrando");
        if (v.getIdMetodoPago() == null) throw new IllegalArgumentException("Elige el método de pago");

        boolean pedidoYaVendido = repository.findByIdPedido(v.getIdPedido()).stream()
                .anyMatch(otra -> !otra.getIdVentas().equals(idVentaActual));
        if (pedidoYaVendido) {
            throw new IllegalArgumentException("El pedido #" + v.getIdPedido() + " ya tiene una venta registrada");
        }
        if (v.getFechaventa() == null) v.setFechaventa(LocalDate.now());
        if (v.getDocumento() == null || v.getDocumento().isBlank()) v.setDocumento("B");
        v.setDocumento(v.getDocumento().trim().toUpperCase());
        if (!v.getDocumento().equals("B") && !v.getDocumento().equals("F")) {
            throw new IllegalArgumentException("El documento debe ser B (boleta) o F (factura)");
        }
        if (v.getEstado() == null || v.getEstado().isBlank()) v.setEstado("1");
        if (v.getIdUsuario() == null) v.setIdUsuario(usuarioActual.id());
        calcularMontos(v);
    }

    private void calcularMontos(Ventas v) {
        List<DetallePedido> lineas = detallePedidoRepository.findByIdPedido(v.getIdPedido());
        if (lineas.isEmpty()) {
            throw new IllegalArgumentException("El pedido #" + v.getIdPedido() + " no tiene productos; agrega líneas en Detalle de pedido primero");
        }
        BigDecimal monto = lineas.stream()
                .filter(d -> !"0".equals(d.getEstado()))
                .map(d -> (d.getPrecio() == null ? BigDecimal.ZERO : d.getPrecio())
                        .multiply(BigDecimal.valueOf(d.getCantidad() == null ? 0 : d.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
        BigDecimal descuento = (v.getDescuento() == null ? BigDecimal.ZERO : v.getDescuento()).setScale(2, RoundingMode.HALF_UP);
        if (descuento.signum() < 0 || descuento.compareTo(monto) > 0) {
            throw new IllegalArgumentException("El descuento debe estar entre 0 y " + monto);
        }
        if (monto.compareTo(MAXIMO_DECIMAL_6_2) > 0) {
            throw new IllegalArgumentException("El monto total (" + monto + ") supera 9999.99, el máximo que admite la tabla VENTAS");
        }
        BigDecimal subtotal = monto.subtract(descuento);
        BigDecimal igv = subtotal.multiply(TASA_IGV).setScale(2, RoundingMode.HALF_UP);
        if (igv.compareTo(MAXIMO_DECIMAL_6_2) > 0) {
            throw new IllegalArgumentException("El IGV (" + igv + ") supera 9999.99, el máximo que admite la tabla VENTAS");
        }
        v.setMontototal(monto);
        v.setDescuento(descuento);
        v.setSubtototal(subtotal);
        v.setIgv(igv);
        v.setTotalpagar(subtotal.add(igv));
    }

    /** Se llama cuando cambian las lineas de un pedido que ya se vendio. */
    @Transactional
    public void recalcularPorPedido(Integer idPedido) {
        if (idPedido == null) return;
        for (Ventas v : repository.findByIdPedido(idPedido)) {
            if (detallePedidoRepository.findByIdPedido(idPedido).isEmpty()) continue;
            calcularMontos(v); // entidad administrada: se guarda al terminar la transaccion
        }
    }
}
