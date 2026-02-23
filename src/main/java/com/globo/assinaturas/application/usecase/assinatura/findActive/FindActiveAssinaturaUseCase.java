package com.globo.assinaturas.application.usecase.assinatura.findActive;

import com.globo.assinaturas.application.dto.AssinaturaDTO;

import java.util.List;

public interface FindActiveAssinaturaUseCase {
    List<AssinaturaDTO> findByActive();
}
