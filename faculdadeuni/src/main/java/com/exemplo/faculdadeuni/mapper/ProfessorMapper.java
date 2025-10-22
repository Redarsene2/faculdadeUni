package com.exemplo.faculdadeuni.mapper;

import com.exemplo.faculdadeuni.dto.ProfessorDTO;
import com.exemplo.faculdadeuni.model.Professor;

public final class ProfessorMapper {

    private ProfessorMapper() {}

    public static Professor toEntity(ProfessorDTO dto) {
        Professor professor = new Professor();
        professor.setMatricula(dto.getMatricula());
        professor.setNome(dto.getNome());
        return professor;
    }

    public static ProfessorDTO toDTO(Professor professor) {
        ProfessorDTO dto = new ProfessorDTO();
        dto.setMatricula(professor.getMatricula());
        dto.setNome(professor.getNome());
        return dto;
    }
}