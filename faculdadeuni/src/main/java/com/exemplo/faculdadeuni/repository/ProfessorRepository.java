package com.exemplo.faculdadeuni.repository;

import com.exemplo.faculdadeuni.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProfessorRepository extends JpaRepository<Professor, Integer> {
	  boolean existsByMatricula(Integer matricula);
	  
	    @Query("SELECT p FROM Professor p JOIN p.disciplinas d WHERE d.id = :disciplinaId")
	    List<Professor> findByDisciplinaId(@Param("disciplinaId") Integer disciplinaId);

}