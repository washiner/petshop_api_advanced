package com.washiner.petshop_api_advanced.domain.entity;

import com.washiner.petshop_api_advanced.domain.enums.RoleUsuario;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String senha;

    // @Enumerated(STRING) — salva o nome do enum no banco (ex: "ADMIN")
    // sem isso salvaria o número da posição (0, 1) — péssimo pra leitura
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private RoleUsuario role;
}