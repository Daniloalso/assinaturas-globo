package com.globo.assinaturas.application.usecase.assinatura.findByid;

import com.globo.assinaturas.application.dto.AssinaturaDTO;
import com.globo.assinaturas.application.mapper.AssinaturaMapper;
import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import com.globo.assinaturas.web.exception.ErrorCode;
import com.globo.assinaturas.web.exception.ValidationException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class FindByIdAssinaturaUseCaseImpl extends BaseLogger implements FindByIdAssinaturaUseCase {

    private final AssinaturaRepository assinaturaRepository;
    private final AssinaturaMapper mapper;

    public FindByIdAssinaturaUseCaseImpl(AssinaturaRepository assinaturaRepository, AssinaturaMapper mapper) {
        this.assinaturaRepository = assinaturaRepository;
        this.mapper = mapper;
    }

    @Override
    @Cacheable(
            value = "assinatura-byid",
            key = "'assinatura:' + #id",
            unless = "#result == null"
    )
    public AssinaturaDTO findById(UUID id) {

        log.info("Buscando assinatura por id {}", id);

        Optional<Assinatura> model = assinaturaRepository.findById(id);

        if (model.isEmpty()) {
            throw new ValidationException(
                    ErrorCode.ASSINATURA_NAO_ENCONTRADA.name(),
                    "Assinatura não encontrada para o id: " + id);
        }

        return mapper.toDTO( model.get());
    }
}
