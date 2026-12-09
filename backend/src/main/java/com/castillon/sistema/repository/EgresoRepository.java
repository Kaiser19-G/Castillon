package com.castillon.sistema.repository;

import com.castillon.sistema.domain.Egreso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EgresoRepository extends JpaRepository<Egreso, Integer> {
}
