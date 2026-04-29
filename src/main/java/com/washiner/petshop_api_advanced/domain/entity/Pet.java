package com.washiner.petshop_api_advanced.domain.entity;

import com.washiner.petshop_api_advanced.domain.enums.EspeciePet;
import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "pets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EspeciePet especie;

    @Column(length = 100)
    private String raca;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal peso;

    // muitos pets pertencem a um dono
    // @JoinColumn — coluna no banco que guarda o id do dono
    @ManyToOne
    @JoinColumn(name = "dono_id", nullable = false)
    private Dono dono;

    // um pet tem vários agendamentos
    @OneToMany(mappedBy = "pet")
    private List<Agendamento> agendamentos;
}