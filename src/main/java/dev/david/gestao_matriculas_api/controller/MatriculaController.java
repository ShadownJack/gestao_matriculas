package dev.david.gestao_matriculas_api.controller;

import dev.david.gestao_matriculas_api.dto.MatriculaRequest;
import dev.david.gestao_matriculas_api.dto.MatriculaResponse;
import dev.david.gestao_matriculas_api.exception.ErroResponse;
import dev.david.gestao_matriculas_api.service.MatriculaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/matriculas")
@RequiredArgsConstructor
@Tag(name = "Matrículas", description = "Endpoints para gerenciamento de matrículas de alunos em cursos")
public class MatriculaController {
    private final MatriculaService service;

    @Operation(summary = "Realizar nova matrícula", description = "Vincula um aluno existente a um curso existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Matrícula realizada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MatriculaResponse.class))),
            @ApiResponse(responseCode = "400", description = "Erro de validação, JSON inválido ou violação de regra de negócio",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class))),
            @ApiResponse(responseCode = "404", description = "Aluno ou curso não encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class))),
            @ApiResponse(responseCode = "409", description = "Conflito de dados (ex.: matrícula duplicada)",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class)))
    })
    @PostMapping
    public ResponseEntity<MatriculaResponse> criarMatricula(@Valid @RequestBody MatriculaRequest request) {
        MatriculaResponse response = service.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Listar todas as matrículas", description = "Retorna a lista de todas as matrículas cadastradas.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de matrículas retornada com sucesso")
    })
    @GetMapping
    public ResponseEntity<List<MatriculaResponse>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @Operation(summary = "Buscar matrícula por ID", description = "Retorna os detalhes de uma matrícula específica pelo seu identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Matrícula encontrada com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = MatriculaResponse.class))),
            @ApiResponse(responseCode = "400", description = "Parâmetro ID inválido",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class))),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<MatriculaResponse> buscarPorId(
            @Parameter(description = "ID da matrícula", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @Operation(summary = "Cancelar/excluir matrícula", description = "Remove uma matrícula existente pelo seu identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Matrícula removida com sucesso", content = @Content),
            @ApiResponse(responseCode = "400", description = "Parâmetro ID inválido",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class))),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class)))
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID da matrícula", example = "1") @PathVariable Long id) {
        service.deletarPorId(id);
        return ResponseEntity.noContent().build();
    }
}