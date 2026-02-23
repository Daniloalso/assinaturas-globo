package com.globo.assinaturas.application.usecase.assinatura.create;

import java.util.UUID;

public record CreateAssinaturaCommand(
        UUID usuarioId,
        Long planoId
) {}
