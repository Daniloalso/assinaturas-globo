package com.globo.assinaturas.application.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.globo.assinaturas.domain.model.StatusAssinatura;

import java.time.LocalDate;
import java.util.UUID;

public record AssinaturaDTO(UUID id,
                            UsuarioDTO usuario,
                            PlanoDTO plano,
                            LocalDate dataInicio,
                            LocalDate dataExpiracao,
                            LocalDate dataCancelamento,
                            StatusAssinatura status
                                ) {


}
