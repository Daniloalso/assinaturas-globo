package com.globo.assinaturas.application.mapper;

import com.globo.assinaturas.application.dto.UsuarioDTO;
import com.globo.assinaturas.domain.model.Usuario;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    UsuarioDTO toDTO(Usuario usuario);
}
