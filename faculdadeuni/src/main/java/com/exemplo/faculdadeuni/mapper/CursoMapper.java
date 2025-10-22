package com.exemplo.faculdadeuni.mapper;

import com.exemplo.faculdadeuni.dto.CursoDTO;
import com.exemplo.faculdadeuni.model.Curso;
import com.exemplo.faculdadeuni.model.Disciplina;
import java.util.stream.Collectors;

public final class CursoMapper {

    private CursoMapper() {
    }

    public static Curso toEntity(CursoDTO dto) {
        Curso curso = new Curso();
        curso.setId(dto.getId());
        curso.setNome(dto.getNome());

        return curso;
    }

    public static CursoDTO toDTO(Curso curso) {
        CursoDTO dto = new CursoDTO();
        dto.setId(curso.getId());
        dto.setNome(curso.getNome());

        if (curso.getDisciplinas() != null) {
            dto.setDisciplinaIds(curso.getDisciplinas().stream()
                    .map(Disciplina::getId)
                    .collect(Collectors.toList()));
        }

        return dto;
    }
}
