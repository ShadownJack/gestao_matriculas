package dev.david.gestao_matriculas_api.dto;

import dev.david.gestao_matriculas_api.entity.Aluno;

public record AlunoResponse(
    Long id,
    String nome,
    String email
) {
    public static AlunoResponse fromEntity(Aluno a){
        return new AlunoResponse(
                a.getId(),
                a.getNome(),
                a.getEmail()
        );
    }
}
