package com.washiner.petshop_api_advanced.controller;

import com.washiner.petshop_api_advanced.dto.request.DonoRequest;
import com.washiner.petshop_api_advanced.dto.response.DonoResponse;
import com.washiner.petshop_api_advanced.service.DonoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/donos")
@Tag(name = "Donos", description = "Gerenciamento de donos de pets")
@RequiredArgsConstructor
public class DonoController {

    private final DonoService donoService;

    @Operation(summary = "Cadastrar dono")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Dono criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "422", description = "CPF ou e-mail já cadastrado")
    })
    @PostMapping
    public ResponseEntity<DonoResponse> criar(@RequestBody @Valid DonoRequest request) {
        return ResponseEntity.status(201).body(donoService.criar(request));
    }

    @Operation(summary = "Listar donos", description = "Retorna todos os donos paginados")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    @GetMapping
    public ResponseEntity<Page<DonoResponse>> listar(Pageable pageable) {
        return ResponseEntity.ok(donoService.listar(pageable));
    }

    @Operation(summary = "Buscar dono por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Dono encontrado"),
            @ApiResponse(responseCode = "404", description = "Dono não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<DonoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(donoService.buscarPorId(id));
    }

    @Operation(summary = "Atualizar dono")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Dono atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Dono não encontrado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<DonoResponse> atualizar(@PathVariable Long id,
                                                  @RequestBody @Valid DonoRequest request) {
        return ResponseEntity.ok(donoService.atualizar(id, request));
    }

    @Operation(summary = "Deletar dono")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Dono deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Dono não encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        donoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
