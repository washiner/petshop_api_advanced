package com.washiner.petshop_api_advanced.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

public record UsuarioRequest(

        @Schema(description = "Nome do usuário", example = "Admin")
        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @Schema(description = "E-mail do usuário", example = "admin@petshop.com")
        @NotBlank(message = "E-mail é obrigatório")
        @Email(message = "E-mail inválido")
        String email,

        @Schema(description = "Senha do usuário", example = "senha123")
        @NotBlank(message = "Senha é obrigatória")
        @Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres")
        String senha

) {}