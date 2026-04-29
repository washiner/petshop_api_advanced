package com.washiner.petshop_api_advanced.service;

import com.washiner.petshop_api_advanced.domain.entity.Agendamento;
import com.washiner.petshop_api_advanced.domain.enums.StatusAgendamento;
import com.washiner.petshop_api_advanced.dto.request.AgendamentoRequest;
import com.washiner.petshop_api_advanced.dto.response.AgendamentoResponse;
import com.washiner.petshop_api_advanced.exception.ResourceNotFoundException;
import com.washiner.petshop_api_advanced.mapper.AgendamentoMapper;
import com.washiner.petshop_api_advanced.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final AgendamentoMapper agendamentoMapper;
    private final PetService petService;
    private final ServicoService servicoService;

    @Transactional
    public AgendamentoResponse criar(AgendamentoRequest request) {
        Agendamento agendamento = agendamentoMapper.toEntity(request);
        // busca pet e servico pelos ids que vieram no request
        agendamento.setPet(petService.buscarEntidade(request.petId()));
        agendamento.setServico(servicoService.buscarEntidade(request.servicoId()));
        // status inicial sempre AGENDADO — cliente não define isso
        agendamento.setStatus(StatusAgendamento.AGENDADO);
        return agendamentoMapper.toResponse(agendamentoRepository.save(agendamento));
    }

    public Page<AgendamentoResponse> listar(Pageable pageable) {
        return agendamentoRepository.findAll(pageable)
                .map(agendamentoMapper::toResponse);
    }

    public AgendamentoResponse buscarPorId(Long id) {
        return agendamentoMapper.toResponse(buscarEntidade(id));
    }

    @Transactional
    public AgendamentoResponse atualizarStatus(Long id, StatusAgendamento status) {
        Agendamento agendamento = buscarEntidade(id);
        agendamento.setStatus(status);
        return agendamentoMapper.toResponse(agendamentoRepository.save(agendamento));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidade(id);
        agendamentoRepository.deleteById(id);
    }

    public Agendamento buscarEntidade(Long id) {
        return agendamentoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agendamento não encontrado: " + id));
    }
}