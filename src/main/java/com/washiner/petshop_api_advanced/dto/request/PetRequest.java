package com.washiner.petshop_api_advanced.dto.request;

import com.washiner.petshop_api_advanced.domain.enums.EspeciePet;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PetRequest(

        @Schema(description = "Nome do pet", example = "Rex")
        @NotBlank(message = "Nome é obrigatório")
        @Size(min = 2, max = 100, message = "Nome deve ter entre 2 e 100 caracteres")
        String nome,

        @Schema(description = "Espécie do pet", example = "CACHORRO")
        @NotNull(message = "Espécie é obrigatória")
        EspeciePet especie,

        @Schema(description = "Raça do pet", example = "Labrador")
        @Size(max = 100, message = "Raça deve ter no máximo 100 caracteres")
        String raca,

        @Schema(description = "Peso do pet em kg", example = "12.50")
        @NotNull(message = "Peso é obrigatório")
        @Positive(message = "Peso deve ser maior que zero")
        BigDecimal peso,

        // o cliente manda só o ID do dono — não o objeto inteiro
        @Schema(description = "ID do dono", example = "1")
        @NotNull(message = "ID do dono é obrigatório")
        Long donoId

) {}