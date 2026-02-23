package com.globo.assinaturas.application.usecase.assinatura.findActive;

import com.globo.assinaturas.application.dto.AssinaturaDTO;
import com.globo.assinaturas.application.mapper.AssinaturaMapper;
import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FindActiveAssinaturaUseCaseImpl extends BaseLogger implements FindActiveAssinaturaUseCase {

    private final AssinaturaRepository assinaturaRepository;
    private final AssinaturaMapper mapper;

    public FindActiveAssinaturaUseCaseImpl(AssinaturaRepository assinaturaRepository,AssinaturaMapper mapper) {
        this.assinaturaRepository = assinaturaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<AssinaturaDTO> findByActive() {

        List<Assinatura> assinaturas = assinaturaRepository.findActiveToday();

        return assinaturas.stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }
}
