package com.washiner.petshop_api_advanced.dto.response;

import com.washiner.petshop_api_advanced.domain.enums.RoleUsuario;

public record UsuarioResponse(
        Long id,
        String nome,
        String email,
        RoleUsuario role
) {}