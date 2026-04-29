package com.washiner.petshop_api_advanced.mapper;

import com.washiner.petshop_api_advanced.domain.entity.Usuario;
import com.washiner.petshop_api_advanced.dto.request.UsuarioRequest;
import com.washiner.petshop_api_advanced.dto.response.UsuarioResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    @Mapping(target = "id", ignore = true)
    // senha será criptografada pelo Service antes de salvar — ignoramos aqui
    @Mapping(target = "senha", ignore = true)
    // role será definida pelo Service — ignoramos aqui
    @Mapping(target = "role", ignore = true)
    Usuario toEntity(UsuarioRequest request);

    UsuarioResponse toResponse(Usuario usuario);
}