package com.globo.assinaturas.infrastructure.repository;

import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.domain.model.StatusAssinatura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


public interface AssinaturaRepository extends JpaRepository<Assinatura, UUID> {

    Assinatura save(Assinatura assinatura);

    Optional<Assinatura> findById(UUID id);

    boolean existsByUsuarioIdAndStatus(UUID usuarioId, StatusAssinatura status);

    @Query("""
    SELECT a FROM Assinatura a
    WHERE a.status = 'ATIVA'
    AND CURRENT_DATE BETWEEN a.dataInicio AND a.dataExpiracao
    """)
    List<Assinatura> findActiveToday();

    @Query("""
    SELECT a FROM Assinatura a
    WHERE a.status = 'ATIVA'
    AND a.dataExpiracao = CURRENT_DATE 
    AND a.dataCancelamento is null
    AND a.tentativasRenovacao < 3   
    """)
    List<Assinatura> findExpiringToday();
}
