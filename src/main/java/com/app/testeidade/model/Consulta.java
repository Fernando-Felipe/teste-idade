package com.app.testeidade.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "consulta")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Consulta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer idade;

    @Column(name = "maior_de_idade", nullable = false)
    private Boolean maiorDeIdade;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;
}
