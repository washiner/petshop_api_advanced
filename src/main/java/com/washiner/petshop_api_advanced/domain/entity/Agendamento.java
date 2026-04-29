package com.washiner.petshop_api_advanced.domain.entity;

import com.washiner.petshop_api_advanced.domain.enums.StatusAgendamento;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "agendamentos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime dataHora;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusAgendamento status;

    @Column(length = 255)
    private String observacao;

    // muitos agendamentos pertencem a um pet
    @ManyToOne
    @JoinColumn(name = "pet_id", nullable = false)
    private Pet pet;

    // muitos agendamentos pertencem a um serviço
    @ManyToOne
    @JoinColumn(name = "servico_id", nullable = false)
    private Servico servico;
}