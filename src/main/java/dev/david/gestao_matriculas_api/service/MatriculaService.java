package dev.david.gestao_matriculas_api.service;

import dev.david.gestao_matriculas_api.dto.MatriculaRequest;
import dev.david.gestao_matriculas_api.dto.MatriculaResponse;
import dev.david.gestao_matriculas_api.entity.Aluno;
import dev.david.gestao_matriculas_api.entity.Curso;
import dev.david.gestao_matriculas_api.entity.Matricula;
import dev.david.gestao_matriculas_api.exception.RecursoNaoEncontradoException;
import dev.david.gestao_matriculas_api.exception.RegraDeNegocioException;
import dev.david.gestao_matriculas_api.repository.AlunoRepository;
import dev.david.gestao_matriculas_api.repository.CursoRepository;
import dev.david.gestao_matriculas_api.repository.MatriculaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MatriculaService {
    private final MatriculaRepository matriculaRepository;
    private final CursoRepository cursoRepository;
    private final AlunoRepository alunoRepository;


    @Transactional
    public MatriculaResponse criar (MatriculaRequest dto){
        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado: " + dto.cursoId()));
        Aluno aluno = alunoRepository.findById(dto.alunoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado: " + dto.alunoId()));
        if (!Boolean.TRUE.equals(curso.getAtivo())){
            throw new RegraDeNegocioException("Curso deve estar ativo");
        }
        if (matriculaRepository.existsByAlunoAndCurso(aluno, curso)){
            throw new RegraDeNegocioException("Aluno já matriculado nesse curso");
        }
        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setCurso(curso);
        matricula.setDataMatricula(dto.dataMatricula());

        Matricula salvo = matriculaRepository.save(matricula);

        return MatriculaResponse.fromEntity(salvo);
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponse> listarTodos(){
        return matriculaRepository.findAll()
                .stream()
                .map(MatriculaResponse::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public MatriculaResponse buscarPorId(Long id){
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Matricula não encontrada: " + id));
        return MatriculaResponse.fromEntity(matricula);
    }

    @Transactional
    public void deletarPorId(Long id){
        if (!matriculaRepository.existsById(id)){
            throw new RecursoNaoEncontradoException("Id não encontrado: " + id);
        }
        matriculaRepository.deleteById(id);
    }
}
