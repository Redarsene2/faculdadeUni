package com.exemplo.faculdadeuni.repository;

import com.exemplo.faculdadeuni.model.Curso;
import com.exemplo.faculdadeuni.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Integer> {
    
    @Query("SELECT d FROM Disciplina d WHERE :curso MEMBER OF d.cursos")
    List<Disciplina> findByCurso(@Param("curso") Curso curso);
}