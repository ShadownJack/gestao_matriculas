package dev.david.gestao_matriculas_api.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErroResponse(
        Instant timestamp,
        int status,
        String erro,
        String mensagem,
        List<CampoErro> campos
) {
    public ErroResponse(int status, String erro, String mensagem) {
        this(Instant.now(), status, erro, mensagem, null);
    }

    public ErroResponse(int status, String erro, String mensagem, List<CampoErro> campos) {
        this(Instant.now(), status, erro, mensagem, campos);
    }

    public record CampoErro(String campo, String mensagem) {}
}
