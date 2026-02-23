package com.globo.assinaturas.application.mapper;

import com.globo.assinaturas.application.dto.PlanoDTO;
import com.globo.assinaturas.domain.model.Plano;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PlanoMapper {
    PlanoDTO toDTO(Plano plano);
}
