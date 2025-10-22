package com.exemplo.faculdadeuni.repository;

import com.exemplo.faculdadeuni.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlunoRepository extends JpaRepository<Aluno, Integer> {
	 boolean existsByMatricula(Integer matricula);
}