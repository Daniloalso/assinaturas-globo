package com.globo.assinaturas.application.usecase.assinatura.create;

import com.globo.assinaturas.domain.model.Assinatura;

public interface CreateAssinaturaUseCase {
    Assinatura execute(CreateAssinaturaCommand command);
}
