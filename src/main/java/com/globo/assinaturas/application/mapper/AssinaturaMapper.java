package com.globo.assinaturas.application.mapper;

import com.globo.assinaturas.application.dto.AssinaturaDTO;
import com.globo.assinaturas.domain.model.Assinatura;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AssinaturaMapper {
    AssinaturaDTO toDTO(Assinatura assinatura);
}
