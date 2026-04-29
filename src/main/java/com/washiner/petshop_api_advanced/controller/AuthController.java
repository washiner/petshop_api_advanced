package com.washiner.petshop_api_advanced.controller;

import com.washiner.petshop_api_advanced.dto.request.LoginRequest;
import com.washiner.petshop_api_advanced.dto.response.LoginResponse;
import com.washiner.petshop_api_advanced.security.TokenService;
import com.washiner.petshop_api_advanced.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
@Tag(name = "Autenticação", description = "Login e geração de token JWT")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final UsuarioService usuarioService;

    @Operation(summary = "Realizar login", description = "Autentica o usuário e retorna o token JWT")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Login realizado com sucesso"),
            @ApiResponse(responseCode = "401", description = "Credenciais inválidas"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest request) {
        // o AuthenticationManager verifica email e senha usando o UserDetailsServiceImpl
        var authToken = new UsernamePasswordAuthenticationToken(request.email(), request.senha());
        authenticationManager.authenticate(authToken);

        // se passou, busca o usuário e gera o token
        var usuario = usuarioService.buscarPorEmail(request.email());
        var token = tokenService.gerarToken(usuario);

        return ResponseEntity.ok(new LoginResponse(token, "Bearer", usuario.getNome(), usuario.getEmail()));
    }
}
