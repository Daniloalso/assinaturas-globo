package com.globo.assinaturas.application.usecase.assinatura.cancel;

import com.globo.assinaturas.domain.model.Assinatura;

import java.util.UUID;

public interface CancelAssinaturaUseCase {
    void cancel(UUID id);
}
