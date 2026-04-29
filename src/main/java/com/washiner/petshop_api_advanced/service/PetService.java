package com.washiner.petshop_api_advanced.service;

import com.washiner.petshop_api_advanced.domain.entity.Pet;
import com.washiner.petshop_api_advanced.dto.request.PetRequest;
import com.washiner.petshop_api_advanced.dto.response.PetResponse;
import com.washiner.petshop_api_advanced.exception.ResourceNotFoundException;
import com.washiner.petshop_api_advanced.mapper.PetMapper;
import com.washiner.petshop_api_advanced.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PetService {

    private final PetRepository petRepository;
    private final PetMapper petMapper;
    private final DonoService donoService;

    @Transactional
    public PetResponse criar(PetRequest request) {
        Pet pet = petMapper.toEntity(request);
        // busca o dono pelo id que veio no request e seta na entidade
        pet.setDono(donoService.buscarEntidade(request.donoId()));
        return petMapper.toResponse(petRepository.save(pet));
    }

    public Page<PetResponse> listar(Pageable pageable) {
        return petRepository.findAll(pageable)
                .map(petMapper::toResponse);
    }

    public PetResponse buscarPorId(Long id) {
        return petMapper.toResponse(buscarEntidade(id));
    }

    @Transactional
    public PetResponse atualizar(Long id, PetRequest request) {
        Pet pet = buscarEntidade(id);
        pet.setNome(request.nome());
        pet.setEspecie(request.especie());
        pet.setRaca(request.raca());
        pet.setPeso(request.peso());
        pet.setDono(donoService.buscarEntidade(request.donoId()));
        return petMapper.toResponse(petRepository.save(pet));
    }

    @Transactional
    public void deletar(Long id) {
        buscarEntidade(id);
        petRepository.deleteById(id);
    }

    // public pois o AgendamentoService vai precisar buscar o Pet pelo id
    public Pet buscarEntidade(Long id) {
        return petRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pet não encontrado: " + id));
    }
}