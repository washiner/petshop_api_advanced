package com.washiner.petshop_api_advanced.controller;

import com.washiner.petshop_api_advanced.domain.enums.StatusAgendamento;
import com.washiner.petshop_api_advanced.dto.request.AgendamentoRequest;
import com.washiner.petshop_api_advanced.dto.response.AgendamentoResponse;
import com.washiner.petshop_api_advanced.service.AgendamentoService;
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
@RequestMapping("/v1/agendamentos")
@Tag(name = "Agendamentos", description = "Gerenciamento de agendamentos de serviços")
@RequiredArgsConstructor
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    @Operation(summary = "Criar agendamento")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agendamento criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "404", description = "Pet ou serviço não encontrado")
    })
    @PostMapping
    public ResponseEntity<AgendamentoResponse> criar(@RequestBody @Valid AgendamentoRequest request) {
        return ResponseEntity.status(201).body(agendamentoService.criar(request));
    }

    @Operation(summary = "Listar agendamentos")
    @GetMapping
    public ResponseEntity<Page<AgendamentoResponse>> listar(Pageable pageable) {
        return ResponseEntity.ok(agendamentoService.listar(pageable));
    }

    @Operation(summary = "Buscar agendamento por ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agendamento encontrado"),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoResponse> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(agendamentoService.buscarPorId(id));
    }

    @Operation(summary = "Atualizar status do agendamento",
            description = "Atualiza o status — AGENDADO, CONFIRMADO, CANCELADO ou CONCLUIDO")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado")
    })
    @PatchMapping("/{id}/status")
    public ResponseEntity<AgendamentoResponse> atualizarStatus(
            @PathVariable Long id,
            @RequestParam StatusAgendamento status) {
        return ResponseEntity.ok(agendamentoService.atualizarStatus(id, status));
    }

    @Operation(summary = "Deletar agendamento")
    @ApiResponse(responseCode = "204", description = "Agendamento deletado com sucesso")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        agendamentoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
