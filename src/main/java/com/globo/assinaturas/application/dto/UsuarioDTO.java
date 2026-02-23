package com.globo.assinaturas.application.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
import java.util.UUID;

public record UsuarioDTO(UUID id,
                         String nome,
                         String email,
                         LocalDate dataNascimento,
                         LocalDate dataCadastro
                         ) {
}
