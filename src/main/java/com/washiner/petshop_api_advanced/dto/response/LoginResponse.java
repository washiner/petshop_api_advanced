package com.washiner.petshop_api_advanced.dto.response;

public record LoginResponse(
        String token,
        String tipo,   // sempre "Bearer"
        String nome,
        String email
) {}