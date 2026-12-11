package dev.david.gestao_matriculas_api.controller;

import dev.david.gestao_matriculas_api.dto.CursoRequest;
import dev.david.gestao_matriculas_api.dto.CursoResponse;
import dev.david.gestao_matriculas_api.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cursos")
@RequiredArgsConstructor
public class CursoController {
    private final CursoService service;

    @PostMapping
    public ResponseEntity<CursoResponse> criar(@Valid @RequestBody CursoRequest request){
        CursoResponse response = service.criarCurso(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<CursoResponse>> listarTodos (){
        return ResponseEntity.ok(service.listarTodos());
    }
    @GetMapping("/{id}")
    public ResponseEntity<CursoResponse> buscarPorId (@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

}
