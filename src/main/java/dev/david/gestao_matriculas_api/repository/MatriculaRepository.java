package dev.david.gestao_matriculas_api.repository;

import dev.david.gestao_matriculas_api.entity.Aluno;
import dev.david.gestao_matriculas_api.entity.Curso;
import dev.david.gestao_matriculas_api.entity.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    boolean existsByAlunoAndCurso(Aluno aluno, Curso curso);
}
