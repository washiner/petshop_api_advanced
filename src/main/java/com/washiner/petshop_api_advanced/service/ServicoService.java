package com.washiner.petshop_api_advanced.service;

import com.washiner.petshop_api_advanced.domain.entity.Servico;
import com.washiner.petshop_api_advanced.dto.request.ServicoRequest;
import com.washiner.petshop_api_advanced.dto.response.ServicoResponse;
import com.washiner.petshop_api_advanced.exception.ResourceNotFoundException;
import com.washiner.petshop_api_advanced.mapper.ServicoMapper;
import com.washiner.petshop_api_advanced.repository.ServicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository servicoRepository;
    private final ServicoMapper servicoMapper;

    @Transactional
    public ServicoResponse criar(ServicoRequest request) {
        Servico servico = servicoMapper.toEntity(request);
        return servicoMapper.toResponse(servicoRepository.save(servico));
    }

    public Page<ServicoResponse> listar(Pageable pageable) {
        return servicoRepository.findAll(pageable)
                .map(servicoMapper::toResponse);
    }

    public ServicoResponse buscarPorId(Long id) {
        return servicoMapper.toResponse(buscarEntidade(id));
    }

    @Transactional
    public ServicoResponse atualizar(Long id, ServicoRequest request) {
        Servico servico = buscarEntidade(id);
        servico.setNome(request.nome());
        servico.setDescricao(request.descricao());
        servico.setPreco(request.preco());
        return servicoMapper.toResponse(servicoRepository.save(servico));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidade(id);
        servicoRepository.deleteById(id);
    }

    // public pois o AgendamentoService vai precisar buscar o Servico pelo id
    public Servico buscarEntidade(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Serviço não encontrado: " + id));
    }
}