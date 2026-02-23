package com.globo.assinaturas.application.usecase.assinatura.findExpiring;

import com.globo.assinaturas.domain.model.Assinatura;

import java.util.List;

public interface FindExpiringAssinaturaUseCase {
    List<Assinatura> findExpiringToday();
}
