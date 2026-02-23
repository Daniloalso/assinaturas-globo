package com.globo.assinaturas.application.usecase.assinatura.create;

import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.domain.model.Plano;
import com.globo.assinaturas.domain.model.StatusAssinatura;
import com.globo.assinaturas.domain.model.Usuario;
import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import com.globo.assinaturas.infrastructure.repository.PlanoRepository;
import com.globo.assinaturas.infrastructure.repository.UsuarioRepository;
import com.globo.assinaturas.web.exception.ErrorCode;
import com.globo.assinaturas.web.exception.NotFoundException;
import com.globo.assinaturas.web.exception.ValidationException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class CreateAssinaturaUseCaseImpl extends BaseLogger implements CreateAssinaturaUseCase   {

    private final AssinaturaRepository assinaturaRepository;
    private final PlanoRepository planoRepository;
    private final UsuarioRepository usuarioRepository;


    public CreateAssinaturaUseCaseImpl(AssinaturaRepository assinaturaRepository, PlanoRepository planoRepository,UsuarioRepository usuarioRepository) {
        this.assinaturaRepository = assinaturaRepository;
        this.planoRepository = planoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Assinatura execute(CreateAssinaturaCommand command) {

        log.info("Criando assinatura para usuarioId={} planoId={}",
                command.usuarioId(), command.planoId());

        validarAssinaturaAtiva(command.usuarioId());

        Usuario usuario = buscarUsuario(command.usuarioId());

        Plano plano = buscarPlanoAtivo(command.planoId());

        Assinatura assinatura = Assinatura.criar(
                usuario,
                plano
        );

        log.info("Evento de pagamento publicado. assinaturaId={}", assinatura.getId());

        return assinaturaRepository.save(assinatura);
    }

    private void validarAssinaturaAtiva(UUID usuarioId) {
        boolean possuiAtiva = assinaturaRepository.existsByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA);

        if (possuiAtiva) {
            throw new ValidationException(
                    ErrorCode.ASSINATURA_ATIVA_EXISTENTE.name(),
                    "Usuário já possui assinatura ativa"
            );
        }
    }

    private Plano buscarPlanoAtivo(Long planoId) {
        return planoRepository
                .findByIdAndAtivoTrue(planoId)
                .orElseThrow(() ->
                        new NotFoundException(
                                ErrorCode.PLANO_NAO_ENCONTRADO.name(),
                                "Plano não encontrado ou inativo"
                        )
                );
    }

    private Usuario buscarUsuario(UUID usuarioId) {
        return usuarioRepository
                .findById(usuarioId)
                .orElseThrow(() ->
                        new NotFoundException(
                                ErrorCode.USUARIO_NAO_ENCONTRADO.name(),
                                "Usuário não encontrado"
                        )
                );
    }
}
