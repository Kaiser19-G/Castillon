package com.castillon.sistema.repository;

import com.castillon.sistema.domain.DeudaGenerada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DeudaGeneradaRepository extends JpaRepository<DeudaGenerada, Integer> {
}
