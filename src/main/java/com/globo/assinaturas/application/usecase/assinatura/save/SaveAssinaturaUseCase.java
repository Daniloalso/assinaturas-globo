package com.globo.assinaturas.application.usecase.assinatura.save;

import com.globo.assinaturas.domain.model.Assinatura;

public interface SaveAssinaturaUseCase {

    Assinatura save(Assinatura assinatura);
}
