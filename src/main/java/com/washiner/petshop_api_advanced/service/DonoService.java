package com.washiner.petshop_api_advanced.service;

import com.washiner.petshop_api_advanced.domain.entity.Dono;
import com.washiner.petshop_api_advanced.dto.request.DonoRequest;
import com.washiner.petshop_api_advanced.dto.response.DonoResponse;
import com.washiner.petshop_api_advanced.exception.BusinessException;
import com.washiner.petshop_api_advanced.exception.ResourceNotFoundException;
import com.washiner.petshop_api_advanced.mapper.DonoMapper;
import com.washiner.petshop_api_advanced.repository.DonoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class DonoService {

    private final DonoRepository donoRepository;
    private final DonoMapper donoMapper;

    @Transactional
    public DonoResponse criar(DonoRequest request) {
        // regra de negócio — CPF e email únicos
        if (donoRepository.existsByCpf(request.cpf())) {
            throw new BusinessException("CPF já cadastrado: " + request.cpf());
        }
        if (donoRepository.existsByEmail(request.email())) {
            throw new BusinessException("E-mail já cadastrado: " + request.email());
        }
        Dono dono = donoMapper.toEntity(request);
        return donoMapper.toResponse(donoRepository.save(dono));
    }

    public Page<DonoResponse> listar(Pageable pageable) {
        return donoRepository.findAll(pageable)
                .map(donoMapper::toResponse);
    }

    public DonoResponse buscarPorId(Long id) {
        return donoMapper.toResponse(buscarEntidade(id));
    }

    @Transactional
    public DonoResponse atualizar(Long id, DonoRequest request) {
        Dono dono = buscarEntidade(id);
        dono.setNome(request.nome());
        dono.setEmail(request.email());
        dono.setTelefone(request.telefone());
        dono.setCpf(request.cpf());
        return donoMapper.toResponse(donoRepository.save(dono));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidade(id);
        donoRepository.deleteById(id);
    }

    // método interno — evita repetir a busca em vários métodos
    // public pois o PetService vai precisar buscar o Dono pelo id
    public Dono buscarEntidade(Long id) {
        return donoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Dono não encontrado: " + id));
    }
}