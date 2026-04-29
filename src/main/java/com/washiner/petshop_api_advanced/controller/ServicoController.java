package com.washiner.petshop_api_advanced.controller;

import com.washiner.petshop_api_advanced.dto.request.ServicoRequest;
import com.washiner.petshop_api_advanced.dto.response.ServicoResponse;
import com.washiner.petshop_api_advanced.service.ServicoService;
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
@RequestMapping("/v1/servicos")
@Tag(name = "Serviços", description = "Gerenciamento de serviços do petshop")
@RequiredArgsConstructor
public class ServicoController {

    private final ServicoService servicoService;

    @Operation(summary = "Cadastrar serviço")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Serviço criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    @PostMapping
    public ResponseEntity<ServicoResponse> criar(@RequestBody @Valid ServicoRequest request) {
        return ResponseEntity.status(201).body(servicoService.criar(request));
    }

    @Operation(summary = "Listar serviços")
    @GetMapping
    public ResponseEntity<Page<ServicoResponse>> listar(Pageable pageable) {
        return ResponseEntity.ok(servicoService.listar(pageable));
    }

    @Operation(summary = "Buscar serviço por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Serviço encontrado"),
            @ApiResponse(responseCode = "404", description = "Serviço não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<ServicoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(servicoService.buscarPorId(id));
    }

    @Operation(summary = "Atualizar serviço")
    @PutMapping("/{id}")
    public ResponseEntity<ServicoResponse> atualizar(@PathVariable Long id,
                                                     @RequestBody @Valid ServicoRequest request) {
        return ResponseEntity.ok(servicoService.atualizar(id, request));
    }

    @Operation(summary = "Deletar serviço")
    @ApiResponse(responseCode = "204", description = "Serviço deletado com sucesso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        servicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
