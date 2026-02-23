package com.globo.assinaturas.web.dto;

import com.globo.assinaturas.domain.model.Assinatura;

import java.util.UUID;

public record AssinaturaResponse(
        UUID id,
        UUID usuarioId,
        String plano,
        String status
) {

    public static AssinaturaResponse from(Assinatura assinatura) {
        return new AssinaturaResponse(
                assinatura.getId(),
                assinatura.getUsuario().getId(),
                assinatura.getPlano().getNome(),
                assinatura.getStatus().name()
        );
    }
}
