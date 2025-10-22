package com.exemplo.faculdadeuni.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ProfessorDTO {

	@NotNull(message = "A matrícula é obrigatória.")
	@Min(value = 1, message = "A matrícula deve ser um número positivo.")
	private Integer matricula; 

	@NotBlank(message = "O nome é obrigatório.")
	private String nome;

	// Getters e Setters 
	public Integer getMatricula() {
	    return matricula;
	}
	public void setMatricula(Integer matricula) {
	    this.matricula = matricula;
	}
	public String getNome() {
	    return nome;
	}
	public void setNome(String nome) {
	    this.nome = nome;
	}
}