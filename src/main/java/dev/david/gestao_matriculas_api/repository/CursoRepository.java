package dev.david.gestao_matriculas_api.repository;

import dev.david.gestao_matriculas_api.entity.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CursoRepository extends JpaRepository<Curso, Integer> {
}
