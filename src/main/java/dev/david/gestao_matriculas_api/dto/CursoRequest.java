package dev.david.gestao_matriculas_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record CursoRequest(
        @NotBlank(message = "Título é obrigatório")
        @Size(min = 3, max = 100, message = "Título deve ter entre 3 a 100 caracteres")
        String titulo,
        @NotNull(message = "Carga horaria é obrigatória")
        @Positive(message = "Carga horária deve ser maior que 0")
        Integer cargaHoraria,
        @NotNull(message = "O curso deve estar ativo ou não ativo")
        Boolean ativo
) {
}
