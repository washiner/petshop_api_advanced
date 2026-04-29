package com.washiner.petshop_api_advanced.service;

import com.washiner.petshop_api_advanced.domain.entity.Usuario;
import com.washiner.petshop_api_advanced.domain.enums.RoleUsuario;
import com.washiner.petshop_api_advanced.dto.request.UsuarioRequest;
import com.washiner.petshop_api_advanced.dto.response.UsuarioResponse;
import com.washiner.petshop_api_advanced.exception.BusinessException;
import com.washiner.petshop_api_advanced.exception.ResourceNotFoundException;
import com.washiner.petshop_api_advanced.mapper.UsuarioMapper;
import com.washiner.petshop_api_advanced.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public UsuarioResponse criar(UsuarioRequest request) {
        if (usuarioRepository.existsByEmail(request.email())) {
            throw new BusinessException("E-mail já cadastrado: " + request.email());
        }
        Usuario usuario = usuarioMapper.toEntity(request);
        // criptografa a senha antes de salvar — nunca salva senha em texto puro
        usuario.setSenha(passwordEncoder.encode(request.senha()));
        // todo usuário criado pela API começa como USER
        usuario.setRole(RoleUsuario.USER);
        return usuarioMapper.toResponse(usuarioRepository.save(usuario));
    }

    public Usuario buscarPorEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado: " + email));
    }
}