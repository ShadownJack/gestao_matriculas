package dev.david.gestao_matriculas_api.controller;

import dev.david.gestao_matriculas_api.dto.MatriculaRequest;
import dev.david.gestao_matriculas_api.dto.MatriculaResponse;
import dev.david.gestao_matriculas_api.service.MatriculaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/matriculas")
@RequiredArgsConstructor
public class MatriculaController {
    private final MatriculaService service;

    @PostMapping
    public ResponseEntity<MatriculaResponse> criarMatricula (@Valid @RequestBody MatriculaRequest request){
        MatriculaResponse response = service.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping
    public ResponseEntity<List<MatriculaResponse>> listarTodos(){
        return ResponseEntity.ok(service.listarTodos());
    }
    @GetMapping("/{id}")
    public ResponseEntity<MatriculaResponse> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id){
        service.deletarPorId(id);
        return ResponseEntity.noContent().build();
    }

}
