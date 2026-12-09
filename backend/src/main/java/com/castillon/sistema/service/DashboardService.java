package com.castillon.sistema.service;

import com.castillon.sistema.domain.Ventas;
import com.castillon.sistema.repository.ClienteRepository;
import com.castillon.sistema.repository.EmpleadoRepository;
import com.castillon.sistema.repository.PedidosRepository;
import com.castillon.sistema.repository.ProductoRepository;
import com.castillon.sistema.repository.VentasRepository;
import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class DashboardService {

    private final VentasRepository ventasRepository;
    private final ClienteRepository clienteRepository;
    private final ProductoRepository productoRepository;
    private final PedidosRepository pedidosRepository;
    private final EmpleadoRepository empleadoRepository;

    public DashboardService(VentasRepository ventasRepository, ClienteRepository clienteRepository,
                            ProductoRepository productoRepository, PedidosRepository pedidosRepository,
                            EmpleadoRepository empleadoRepository) {
        this.ventasRepository = ventasRepository;
        this.clienteRepository = clienteRepository;
        this.productoRepository = productoRepository;
        this.pedidosRepository = pedidosRepository;
        this.empleadoRepository = empleadoRepository;
    }

    public Map<String, Object> resumen() {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("ventas", ventasRepository.count());
        data.put("clientes", clienteRepository.count());
        data.put("productos", productoRepository.count());
        data.put("pedidos", pedidosRepository.count());
        data.put("empleados", empleadoRepository.count());

        BigDecimal total = ventasRepository.findAll().stream()
                .map(Ventas::getTotalpagar)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        data.put("montoVentas", total);

        List<Ventas> recientes = ventasRepository
                .findAll(PageRequest.of(0, 5, Sort.by(Sort.Direction.DESC, "idVentas")))
                .getContent();
        data.put("ultimasVentas", recientes);
        return data;
    }
}
