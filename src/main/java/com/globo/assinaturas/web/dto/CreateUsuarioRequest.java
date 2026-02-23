package com.globo.assinaturas.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record CreateUsuarioRequest(
      @NotBlank String nome,
      @NotBlank @Email String email,
      @NotBlank String senha,
      @NotNull LocalDate dataNascimento
) {}
