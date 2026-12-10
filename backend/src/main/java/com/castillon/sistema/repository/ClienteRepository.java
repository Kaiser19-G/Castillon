package com.castillon.sistema.repository;

import com.castillon.sistema.domain.Cliente;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
    Optional<Cliente> findFirstByIdPersonaOrderByIdClienteAsc(Integer idPersona);

    Optional<Cliente> findFirstByIdEmpresaOrderByIdClienteAsc(Integer idEmpresa);
}
