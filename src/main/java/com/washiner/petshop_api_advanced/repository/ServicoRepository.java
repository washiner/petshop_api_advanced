package com.washiner.petshop_api_advanced.repository;

import com.washiner.petshop_api_advanced.domain.entity.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ServicoRepository extends JpaRepository<Servico, Long> {
}