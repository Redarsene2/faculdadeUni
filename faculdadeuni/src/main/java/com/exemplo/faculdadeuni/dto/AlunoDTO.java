package com.exemplo.faculdadeuni.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AlunoDTO {

    @NotNull(message = "A matrícula é obrigatória.")
    @Min(value = 1, message = "A matrícula deve ser um número positivo.")
    private Integer matricula; 
    

    @NotBlank(message = "O nome é obrigatório.")
    private String nome;

    @NotBlank(message = "A rua é obrigatória.")
    private String rua;

    @NotNull(message = "O número é obrigatório.")
    @Min(value = 1, message = "O número deve ser positivo.")
    private Integer numero; 

    private String complemento; 
    private String endereco;
    private String cursoNome;

    @NotBlank(message = "O CEP é obrigatório.")
    private String cep;

    @NotBlank(message = "A cidade é obrigatória.")
    private String cidade;

    @NotBlank(message = "O estado é obrigatório.")
    private String estado;
    
    @NotNull(message = "É obrigatório selecionar um curso.")
    private Integer cursoId;
    
    private Integer disciplinaId;
  
    
    //get e sett
    
	public Integer getMatricula() {
		return matricula;
	}
	public String getCursoNome() {
		return cursoNome;
	}
	public void setCursoNome(String cursoNome) {
		this.cursoNome = cursoNome;
	}
	public String getRua() {
		return rua;
	}
	public void setRua(String rua) {
		this.rua = rua;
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
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	public Integer getNumero() {
		return numero;
	}
	public void setNumero(Integer numero) {
		this.numero = numero;
	}
	public String getComplemento() {
		return complemento;
	}
	public void setComplemento(String complemento) {
		this.complemento = complemento;
	}
	public String getCep() {
		return cep;
	}
	public void setCep(String cep) {
		this.cep = cep;
	}
	public String getCidade() {
		return cidade;
	}
	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
    public Integer getCursoId() {
        return cursoId;
    }

    public void setCursoId(Integer cursoId) {
        this.cursoId = cursoId;
    }
    public Integer getDisciplinaId() {
        return disciplinaId;
    }

    public void setDisciplinaId(Integer disciplinaId) {
        this.disciplinaId = disciplinaId;
    }
}