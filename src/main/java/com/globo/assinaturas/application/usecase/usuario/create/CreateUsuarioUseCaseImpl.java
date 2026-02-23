package com.globo.assinaturas.application.usecase.usuario.create;

import com.globo.assinaturas.domain.model.Usuario;
import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.repository.UsuarioRepository;
import com.globo.assinaturas.web.exception.ErrorCode;
import com.globo.assinaturas.web.exception.ValidationException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;


@Service
public class CreateUsuarioUseCaseImpl extends BaseLogger implements CreateUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    public CreateUsuarioUseCaseImpl( UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Usuario execute(CreateUsuarioCommand command) {

        log.info("Criando usuário para nome={} email={} dataNascimento={}",
                command.nome(),
                command.email(),
                command.dataNascimento());

        validarEmailCadastrado(command.email());

        Usuario usuario = Usuario.criar(
                command.nome(),
                command.email(),
                command.senha(),
                command.dataNascimento()
        );

        log.info("Evento de pagamento publicado. assinaturaId={}", usuario.getId());

        return usuarioRepository.save(usuario);
    }

    private void validarEmailCadastrado(String email) {
        boolean possuiAtiva = usuarioRepository.existsByEmail(email);

        if (possuiAtiva) {
            throw new ValidationException(
                    ErrorCode.EMAIL_JA_FOI_CADASTRADO.name(),
                    "Email já foi cadastrado"
            );
        }
    }


}
