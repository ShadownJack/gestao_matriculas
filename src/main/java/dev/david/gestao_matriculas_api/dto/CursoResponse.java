package dev.david.gestao_matriculas_api.dto;

import dev.david.gestao_matriculas_api.entity.Curso;
public record CursoResponse(
        Long id,
        String titulo,
        Integer cargaHoraria,
        Boolean ativo
) {
    public static CursoResponse fromEntity(Curso c){
        return new CursoResponse(
                c.getId(),
                c.getTitulo(),
                c.getCargaHoraria(),
                c.getAtivo()
        );
    }
}
