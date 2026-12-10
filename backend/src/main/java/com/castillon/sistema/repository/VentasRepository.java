package com.castillon.sistema.repository;

import com.castillon.sistema.domain.Ventas;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VentasRepository extends JpaRepository<Ventas, Integer> {
    List<Ventas> findByIdPedido(Integer idPedido);
}
