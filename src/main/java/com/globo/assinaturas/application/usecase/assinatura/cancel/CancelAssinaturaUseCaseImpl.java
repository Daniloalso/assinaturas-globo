package com.globo.assinaturas.application.usecase.assinatura.cancel;

import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import com.globo.assinaturas.web.exception.ErrorCode;
import com.globo.assinaturas.web.exception.ValidationException;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
public class CancelAssinaturaUseCaseImpl extends BaseLogger implements CancelAssinaturaUseCase {

    private final AssinaturaRepository assinaturaRepository;

    public CancelAssinaturaUseCaseImpl(AssinaturaRepository assinaturaRepository) {
        this.assinaturaRepository = assinaturaRepository;
    }


    @Override
    public void cancel(UUID id) {
        log.info("Cancelando assinatura {}", id);

        Optional<Assinatura> assinatura = assinaturaRepository.findById(id);

        if (assinatura.isEmpty()) {
            throw new ValidationException(
                    ErrorCode.ASSINATURA_NAO_ENCONTRADA.name(),
                    "Assinatura não encontrada"
            );
        }

        assinatura.get().registrarCancelamento();

        assinaturaRepository.save(assinatura.get());

        log.info("Cancelando assinatura {}", id);
    }
}
