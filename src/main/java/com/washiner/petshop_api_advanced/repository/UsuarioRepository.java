package com.washiner.petshop_api_advanced.repository;

import com.washiner.petshop_api_advanced.domain.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // usado pelo Spring Security para buscar o usuário pelo email no login
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
}