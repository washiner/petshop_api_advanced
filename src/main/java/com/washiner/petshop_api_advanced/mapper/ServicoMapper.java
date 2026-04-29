package com.washiner.petshop_api_advanced.mapper;

import com.washiner.petshop_api_advanced.domain.entity.Servico;
import com.washiner.petshop_api_advanced.dto.request.ServicoRequest;
import com.washiner.petshop_api_advanced.dto.response.ServicoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ServicoMapper {

    @Mapping(target = "id", ignore = true)
    Servico toEntity(ServicoRequest request);

    ServicoResponse toResponse(Servico servico);
}