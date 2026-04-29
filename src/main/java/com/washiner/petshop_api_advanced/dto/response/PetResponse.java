package com.washiner.petshop_api_advanced.dto.response;

import com.washiner.petshop_api_advanced.domain.enums.EspeciePet;
import java.math.BigDecimal;

public record PetResponse(
        Long id,
        String nome,
        EspeciePet especie,
        String raca,
        BigDecimal peso,
        // no response mostramos o nome do dono, não o ID
        String nomeDono
) {}