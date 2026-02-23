package com.globo.assinaturas.infrastructure.repository;

import com.globo.assinaturas.domain.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;


public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Optional<Usuario> findById(UUID id);

    Boolean existsByEmail(String email);
}
