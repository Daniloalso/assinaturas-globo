package com.globo.assinaturas.web.dto;

import jakarta.validation.constraints.NegativeOrZero;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateAssinaturaRequest(
        @NotNull UUID usuarioId,
        @NotNull Long planoId
) {}
