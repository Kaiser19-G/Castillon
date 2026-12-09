package com.castillon.sistema.repository;

import com.castillon.sistema.domain.Mesas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MesasRepository extends JpaRepository<Mesas, Integer> {
}
