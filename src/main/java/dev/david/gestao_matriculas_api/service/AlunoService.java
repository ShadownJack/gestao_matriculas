package dev.david.gestao_matriculas_api.service;

import dev.david.gestao_matriculas_api.dto.AlunoRequest;
import dev.david.gestao_matriculas_api.dto.AlunoResponse;
import dev.david.gestao_matriculas_api.entity.Aluno;
import dev.david.gestao_matriculas_api.exception.RecursoNaoEncontradoException;
import dev.david.gestao_matriculas_api.repository.AlunoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunoService {
    private final AlunoRepository repository;

    @Transactional
    public AlunoResponse criarAluno(AlunoRequest dto){
        Aluno aluno = new Aluno();
        aluno.setNome(dto.nome());
        aluno.setEmail(dto.email());
        Aluno salvo = repository.save(aluno);

        return AlunoResponse.fromEntity(salvo);
    }

    @Transactional(readOnly = true)
    public List<AlunoResponse> listarTodos(){
        return repository.findAll()
                .stream()
                .map(AlunoResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public AlunoResponse buscarPorId(Long id){
        Aluno aluno = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado: " + id));
        return AlunoResponse.fromEntity(aluno);
    }

}
