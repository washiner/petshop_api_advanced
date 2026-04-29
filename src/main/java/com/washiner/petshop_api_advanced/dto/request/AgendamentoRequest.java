package com.washiner.petshop_api_advanced.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AgendamentoRequest(

        @Schema(description = "Data e hora do agendamento", example = "2025-06-15T14:00:00")
        @NotNull(message = "Data e hora são obrigatórios")
        @Future(message = "O agendamento deve ser em uma data futura")
        LocalDateTime dataHora,

        @Schema(description = "Observação", example = "Pet nervoso com estranhos")
        @Size(max = 255, message = "Observação deve ter no máximo 255 caracteres")
        String observacao,

        @Schema(description = "ID do pet", example = "1")
        @NotNull(message = "ID do pet é obrigatório")
        Long petId,

        @Schema(description = "ID do serviço", example = "1")
        @NotNull(message = "ID do serviço é obrigatório")
        Long servicoId

) {}