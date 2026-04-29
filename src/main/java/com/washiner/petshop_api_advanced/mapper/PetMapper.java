package com.washiner.petshop_api_advanced.mapper;

import com.washiner.petshop_api_advanced.domain.entity.Pet;
import com.washiner.petshop_api_advanced.dto.request.PetRequest;
import com.washiner.petshop_api_advanced.dto.response.PetResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PetMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "agendamentos", ignore = true)
    // o dono vem pelo Service — aqui ignoramos e o Service seta manualmente
    @Mapping(target = "dono", ignore = true)
    Pet toEntity(PetRequest request);

    // dono.nome → nomeDoно no response
    @Mapping(source = "dono.nome", target = "nomeDono")
    PetResponse toResponse(Pet pet);
}