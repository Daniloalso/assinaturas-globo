package com.globo.assinaturas.application.usecase.assinatura.findByid;

import com.globo.assinaturas.application.dto.AssinaturaDTO;
import com.globo.assinaturas.domain.model.Assinatura;

import java.util.UUID;

public interface FindByIdAssinaturaUseCase {

    AssinaturaDTO findById(UUID id);
}
