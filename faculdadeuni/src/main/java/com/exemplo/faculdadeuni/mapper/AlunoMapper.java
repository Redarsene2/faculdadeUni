package com.exemplo.faculdadeuni.mapper;

import com.exemplo.faculdadeuni.dto.AlunoDTO;
import com.exemplo.faculdadeuni.model.Aluno;
import com.exemplo.faculdadeuni.model.Endereco;

public class AlunoMapper {

    public static Aluno toEntity(AlunoDTO dto) {
        Aluno aluno = new Aluno();
        aluno.setMatricula(dto.getMatricula());
        aluno.setNome(dto.getNome());

        Endereco endereco = new Endereco();
        endereco.setRua(dto.getRua());
        endereco.setNumero(dto.getNumero());
        endereco.setComplemento(dto.getComplemento());
        endereco.setCep(dto.getCep());
        endereco.setCidade(dto.getCidade());
        endereco.setEstado(dto.getEstado());
        aluno.setEndereco(endereco);

        return aluno;
    }

    public static AlunoDTO toDTO(Aluno aluno) {
        AlunoDTO dto = new AlunoDTO();
        dto.setMatricula(aluno.getMatricula());
        dto.setNome(aluno.getNome());
        if (aluno.getEndereco() != null) {
            dto.setRua(aluno.getEndereco().getRua());
            dto.setNumero(aluno.getEndereco().getNumero());
            dto.setComplemento(aluno.getEndereco().getComplemento());
            dto.setCep(aluno.getEndereco().getCep());
            dto.setCidade(aluno.getEndereco().getCidade());
            dto.setEstado(aluno.getEndereco().getEstado());

        }
        if (aluno.getCurso() != null) {
            dto.setCursoId(aluno.getCurso().getId());
            dto.setCursoNome(aluno.getCurso().getNome());
        }
        if (aluno.getDisciplina() != null) {
            dto.setDisciplinaId(aluno.getDisciplina().getId());
        }
        return dto;
    }
}