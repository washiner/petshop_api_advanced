package com.washiner.petshop_api_advanced.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "servicos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Servico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 255)
    private String descricao;

    // BigDecimal — tipo correto pra dinheiro, nunca use double pra preço
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;
}