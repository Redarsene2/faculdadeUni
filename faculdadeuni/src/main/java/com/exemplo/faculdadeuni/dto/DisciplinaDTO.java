package com.exemplo.faculdadeuni.dto;

import java.util.List;

import jakarta.validation.constraints.NotBlank;

public class DisciplinaDTO {

    private int id;
    @NotBlank(message = "O nome da disciplina é obrigatório.")
    private String nome;
    private List<Integer> professorIds;

    // Getters e Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Integer> getProfessorIds() {
        return professorIds;
    }

    public void setProfessorIds(List<Integer> professorIds) {
        this.professorIds = professorIds;
    }
}