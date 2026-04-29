package com.washiner.petshop_api_advanced.dto.response;

import com.washiner.petshop_api_advanced.domain.enums.StatusAgendamento;
import java.time.LocalDateTime;

public record AgendamentoResponse(
        Long id,
        LocalDateTime dataHora,
        StatusAgendamento status,
        String observacao,
        String nomePet,
        String nomeServico,
        String nomeDono
) {}