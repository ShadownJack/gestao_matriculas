package dev.david.gestao_matriculas_api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AlunoRequest(
        @NotBlank(message = "Nome é obrigatório")
        @Size(min = 2, max = 100, message = "Nome deve ter entre 2 a 100 caracteres")
        String nome,
        @NotBlank(message = "E-mail é obrigatório")
        @Email(message = "Verifique se o email está correto")
        String email
) {
}
