package com.globo.assinaturas.application.usecase.assinatura.save;

import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import org.springframework.stereotype.Service;

@Service
public class SaveAssinaturaUseCaseImpl extends BaseLogger implements SaveAssinaturaUseCase {

    AssinaturaRepository assinaturaRepository;

    public SaveAssinaturaUseCaseImpl(AssinaturaRepository assinaturaRepository) {
        this.assinaturaRepository = assinaturaRepository;
    }

    @Override
    public Assinatura save(Assinatura assinatura) {
        log.info("Salvando assinatura usuario {} plano {}",assinatura.getUsuario().getId(),assinatura.getPlano().getId());

        assinatura = assinaturaRepository.save(assinatura);

        log.info("Assinatura salva com sucesso");
        return assinatura;
    }
}
