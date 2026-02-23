package com.globo.assinaturas.web.dto;

import com.globo.assinaturas.domain.model.Usuario;

import java.time.LocalDate;

public record UsuarioResponse(
        String nome,
        String email,
        String senha,
        LocalDate dataNascimento
) {

    public static UsuarioResponse from(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getSenha(),
                usuario.getDataNascimento()
        );
    }
}
