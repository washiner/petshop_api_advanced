package com.washiner.petshop_api_advanced.repository;

import com.washiner.petshop_api_advanced.domain.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
}