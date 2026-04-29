package com.washiner.petshop_api_advanced.mapper;

import com.washiner.petshop_api_advanced.domain.entity.Dono;
import com.washiner.petshop_api_advanced.dto.request.DonoRequest;
import com.washiner.petshop_api_advanced.dto.response.DonoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface DonoMapper {

    // request → entity
    // id ignorado — quem gera é o banco
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "pets", ignore = true)
    Dono toEntity(DonoRequest request);

    // entity → response
    DonoResponse toResponse(Dono dono);
}