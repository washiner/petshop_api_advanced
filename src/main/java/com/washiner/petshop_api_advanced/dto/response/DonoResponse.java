package com.washiner.petshop_api_advanced.dto.response;

public record DonoResponse(
        Long id,
        String nome,
        String email,
        String telefone,
        String cpf
) {}