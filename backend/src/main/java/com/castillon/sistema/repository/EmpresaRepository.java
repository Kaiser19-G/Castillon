package com.castillon.sistema.repository;

import com.castillon.sistema.domain.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {
    boolean existsByRuc(String ruc);

    boolean existsByRucAndIdEmpresaNot(String ruc, Integer idEmpresa);
}
