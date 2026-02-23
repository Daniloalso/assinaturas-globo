package com.globo.assinaturas.application.usecase.usuario.create;

import com.globo.assinaturas.domain.model.Usuario;

public interface CreateUsuarioUseCase {

    Usuario execute(CreateUsuarioCommand command);

}
