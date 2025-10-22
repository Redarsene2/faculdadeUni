package com.exemplo.faculdadeuni.mapper;

import com.exemplo.faculdadeuni.dto.DisciplinaDTO;
import com.exemplo.faculdadeuni.model.Disciplina;
import com.exemplo.faculdadeuni.model.Professor;

import java.util.stream.Collectors;

public final class DisciplinaMapper {

    private DisciplinaMapper() {}

    public static Disciplina toEntity(DisciplinaDTO dto) {
        Disciplina disciplina = new Disciplina();
        disciplina.setId(dto.getId());
        disciplina.setNome(dto.getNome());

        return disciplina;
    }

    public static DisciplinaDTO toDTO(Disciplina disciplina) {
        DisciplinaDTO dto = new DisciplinaDTO();
        dto.setId(disciplina.getId());
        dto.setNome(disciplina.getNome());

        if (disciplina.getProfessores() != null) {
            dto.setProfessorIds(disciplina.getProfessores().stream()
                    .map(Professor::getMatricula)
                    .collect(Collectors.toList()));
        }

        return dto;
    }
}