package com.globo.assinaturas.application.usecase.assinatura.findExpiring;

import com.globo.assinaturas.application.mapper.AssinaturaMapper;
import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FindExpiringAssinaturaUseCaseImpl extends BaseLogger implements FindExpiringAssinaturaUseCase {

    private final AssinaturaRepository assinaturaRepository;
    private final AssinaturaMapper mapper;

    public FindExpiringAssinaturaUseCaseImpl(AssinaturaRepository assinaturaRepository, AssinaturaMapper mapper) {
        this.assinaturaRepository = assinaturaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Assinatura> findExpiringToday() {

        List<Assinatura> lst = assinaturaRepository.findExpiringToday();

        return lst;
    }
}
