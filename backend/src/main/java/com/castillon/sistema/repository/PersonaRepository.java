package com.castillon.sistema.repository;

import com.castillon.sistema.domain.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonaRepository extends JpaRepository<Persona, Integer> {
    boolean existsByDni(String dni);

    boolean existsByDniAndIdPersonaNot(String dni, Integer idPersona);
}
