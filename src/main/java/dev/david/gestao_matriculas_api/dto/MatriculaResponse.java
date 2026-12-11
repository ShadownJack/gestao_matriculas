package dev.david.gestao_matriculas_api.dto;

import dev.david.gestao_matriculas_api.entity.Matricula;

import java.time.LocalDate;

public record MatriculaResponse(
        Long id,
        LocalDate dataMatricula,
        AlunoResumo aluno,
        CursoResumo curso
) {
    public record AlunoResumo(Long id, String nome){}
    public record CursoResumo(Long id, String titulo){}

    public static MatriculaResponse fromEntity(Matricula m){
        return new MatriculaResponse(
                m.getId(),
                m.getDataMatricula(),
                new AlunoResumo(m.getAluno().getId(), m.getAluno().getNome()),
                new CursoResumo(m.getCurso().getId(), m.getCurso().getTitulo())
        );
    }
}
