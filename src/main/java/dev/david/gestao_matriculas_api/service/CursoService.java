package dev.david.gestao_matriculas_api.service;

import dev.david.gestao_matriculas_api.dto.CursoRequest;
import dev.david.gestao_matriculas_api.dto.CursoResponse;
import dev.david.gestao_matriculas_api.entity.Curso;
import dev.david.gestao_matriculas_api.exception.RecursoNaoEncontradoException;
import dev.david.gestao_matriculas_api.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CursoService {
    private final CursoRepository repository;

    @Transactional
    public CursoResponse criarCurso (CursoRequest dto){
        Curso curso = new Curso();
        curso.setTitulo(dto.titulo());
        curso.setCargaHoraria(dto.cargaHoraria());
        curso.setAtivo(dto.ativo());

        Curso salvo = repository.save(curso);

        return CursoResponse.fromEntity(salvo);
    }

    @Transactional(readOnly = true)
    public List<CursoResponse> listarTodos (){
        return repository.findAll()
                .stream()
                .map(CursoResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public CursoResponse buscarPorId (Long id){
        Curso curso = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado: " + id));

        return CursoResponse.fromEntity(curso);
    }

}
