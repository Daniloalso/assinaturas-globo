package com.globo.assinaturas.infrastructure.repository;

import com.globo.assinaturas.domain.model.Plano;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface PlanoRepository extends JpaRepository<Plano, Long> {

    Optional<Plano> findById(Long id);

    Optional<Plano> findByIdAndAtivoTrue(Long id);
}
