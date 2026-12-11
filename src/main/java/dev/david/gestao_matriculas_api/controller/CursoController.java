package dev.david.gestao_matriculas_api.controller;

import dev.david.gestao_matriculas_api.dto.CursoRequest;
import dev.david.gestao_matriculas_api.dto.CursoResponse;
import dev.david.gestao_matriculas_api.exception.ErroResponse;
import dev.david.gestao_matriculas_api.service.CursoService;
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
@RequestMapping("/api/v1/cursos")
@RequiredArgsConstructor
@Tag(name = "Cursos", description = "Endpoints para gerenciamento de cursos")
public class CursoController {
    private final CursoService service;

    @Operation(summary = "Cadastrar novo curso", description = "Cria um novo curso a partir dos dados informados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Curso criado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CursoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Erro de validação, JSON inválido ou violação de regra de negócio",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class))),
            @ApiResponse(responseCode = "409", description = "Conflito de dados",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class)))
    })
    @PostMapping
    public ResponseEntity<CursoResponse> criar(@Valid @RequestBody CursoRequest request) {
        CursoResponse response = service.criarCurso(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Listar todos os cursos", description = "Retorna a lista de todos os cursos cadastrados.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Lista de cursos retornada com sucesso")
    })
    @GetMapping
    public ResponseEntity<List<CursoResponse>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @Operation(summary = "Buscar curso por ID", description = "Retorna os dados de um curso específico pelo seu identificador.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Curso encontrado com sucesso",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CursoResponse.class))),
            @ApiResponse(responseCode = "400", description = "Parâmetro ID inválido",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class))),
            @ApiResponse(responseCode = "404", description = "Curso não encontrado",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ErroResponse.class)))
    })
    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> buscarPorId(
            @Parameter(description = "ID do curso", example = "1") @PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}