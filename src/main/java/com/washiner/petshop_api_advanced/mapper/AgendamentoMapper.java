package com.washiner.petshop_api_advanced.mapper;

import com.washiner.petshop_api_advanced.domain.entity.Agendamento;
import com.washiner.petshop_api_advanced.dto.request.AgendamentoRequest;
import com.washiner.petshop_api_advanced.dto.response.AgendamentoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AgendamentoMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    // pet e servico vem pelo Service — ignoramos aqui
    @Mapping(target = "pet", ignore = true)
    @Mapping(target = "servico", ignore = true)
    Agendamento toEntity(AgendamentoRequest request);

    // mapeamentos do response — busca campos dentro dos objetos relacionados
    @Mapping(source = "pet.nome", target = "nomePet")
    @Mapping(source = "servico.nome", target = "nomeServico")
    @Mapping(source = "pet.dono.nome", target = "nomeDono")
    AgendamentoResponse toResponse(Agendamento agendamento);
}