package com.globo.assinaturas.application.usecase.usuario.create;

import java.time.LocalDate;

public record CreateUsuarioCommand(
        String nome,
        String email,
        String senha,
        LocalDate dataNascimento
) {}
