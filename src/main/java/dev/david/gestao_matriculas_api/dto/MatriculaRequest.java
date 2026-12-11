package dev.david.gestao_matriculas_api.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record MatriculaRequest(
        @NotNull(message = "Data da matrícula é obrigatória")
        LocalDate dataMatricula,
        @NotNull(message = "ID do Aluno é obrigatório")
        Long alunoId,
        @NotNull(message = "ID do curso é obrigatório")
        Long cursoId
) {
}
