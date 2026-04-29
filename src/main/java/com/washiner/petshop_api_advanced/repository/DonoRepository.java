package com.washiner.petshop_api_advanced.repository;

import com.washiner.petshop_api_advanced.domain.entity.Dono;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DonoRepository extends JpaRepository<Dono, Long> {
    boolean existsByCpf(String cpf);
    boolean existsByEmail(String email);
}