package com.washiner.petshop_api_advanced.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "donos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Dono {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false, length = 20)
    private String telefone;

    @Column(nullable = false, unique = true, length = 14)
    private String cpf;

    // um dono tem vários pets
    // mappedBy = "dono" — o lado dono do relacionamento está na Entity Pet
    @OneToMany(mappedBy = "dono")
    private List<Pet> pets;
}