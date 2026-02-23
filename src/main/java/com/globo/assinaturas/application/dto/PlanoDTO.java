package com.globo.assinaturas.application.dto;

import java.math.BigDecimal;

public record PlanoDTO (Long id,
                        String nome,
                        BigDecimal valor,
                        boolean ativo
                        ){
}
