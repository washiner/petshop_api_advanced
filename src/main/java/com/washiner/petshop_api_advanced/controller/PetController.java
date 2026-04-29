package com.washiner.petshop_api_advanced.controller;

import com.washiner.petshop_api_advanced.dto.request.PetRequest;
import com.washiner.petshop_api_advanced.dto.response.PetResponse;
import com.washiner.petshop_api_advanced.service.PetService;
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
@RequestMapping("/v1/pets")
@Tag(name = "Pets", description = "Gerenciamento de pets")
@RequiredArgsConstructor
public class PetController {

    private final PetService petService;

    @Operation(summary = "Cadastrar pet")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Pet criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Dono não encontrado")
    })
    @PostMapping
    public ResponseEntity<PetResponse> criar(@RequestBody @Valid PetRequest request) {
        return ResponseEntity.status(201).body(petService.criar(request));
    }

    @Operation(summary = "Listar pets")
    @GetMapping
    public ResponseEntity<Page<PetResponse>> listar(Pageable pageable) {
        return ResponseEntity.ok(petService.listar(pageable));
    }

    @Operation(summary = "Buscar pet por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Pet encontrado"),
            @ApiResponse(responseCode = "404", description = "Pet não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<PetResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(petService.buscarPorId(id));
    }

    @Operation(summary = "Atualizar pet")
    @PutMapping("/{id}")
    public ResponseEntity<PetResponse> atualizar(@PathVariable Long id,
                                                 @RequestBody @Valid PetRequest request) {
        return ResponseEntity.ok(petService.atualizar(id, request));
    }

    @Operation(summary = "Deletar pet")
    @ApiResponse(responseCode = "204", description = "Pet deletado com sucesso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        petService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
