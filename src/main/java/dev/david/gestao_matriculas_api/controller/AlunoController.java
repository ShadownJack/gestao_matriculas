package dev.david.gestao_matriculas_api.controller;

import dev.david.gestao_matriculas_api.dto.AlunoRequest;
import dev.david.gestao_matriculas_api.dto.AlunoResponse;
import dev.david.gestao_matriculas_api.service.AlunoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/alunos")
@RequiredArgsConstructor
public class AlunoController {
    private final AlunoService service;

    @PostMapping
    public ResponseEntity<AlunoResponse> criar (@Valid @RequestBody AlunoRequest request){
        AlunoResponse response = service.criarAluno(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping
    public ResponseEntity<List<AlunoResponse>> listarTodos(){
        return ResponseEntity.ok(service.listarTodos());
    }
    @GetMapping("/{id}")
    public ResponseEntity<AlunoResponse> buscarPorId (@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
