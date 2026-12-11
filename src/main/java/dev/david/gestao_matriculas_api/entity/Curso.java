package dev.david.gestao_matriculas_api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "curso_tb")
public class Curso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "titulo", nullable = false, unique = true)
    private String titulo;
    @Column(name = "carga_horaria", nullable = false)
    private Integer cargaHoraria;
    @Column(name = "ativo", nullable = false)
    private Boolean ativo;
}
