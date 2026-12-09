package com.castillon.sistema.repository;

import com.castillon.sistema.domain.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    java.util.Optional<Usuario> findByLogeo(String logeo);
}
