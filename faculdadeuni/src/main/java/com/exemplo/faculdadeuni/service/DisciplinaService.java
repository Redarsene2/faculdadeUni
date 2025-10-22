package com.exemplo.faculdadeuni.service;

import com.exemplo.faculdadeuni.dto.DisciplinaDTO;
import com.exemplo.faculdadeuni.mapper.DisciplinaMapper;
import com.exemplo.faculdadeuni.model.Curso;
import com.exemplo.faculdadeuni.model.Disciplina;
import com.exemplo.faculdadeuni.model.Professor;
import com.exemplo.faculdadeuni.repository.DisciplinaRepository;
import com.exemplo.faculdadeuni.repository.ProfessorRepository;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.exemplo.faculdadeuni.repository.CursoRepository;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class DisciplinaService {

    @Autowired
    private DisciplinaRepository disciplinaRepository;

    @Autowired
    private ProfessorRepository professorRepository; // 
    
    @Autowired
    private CursoRepository cursoRepository; 

    @Transactional
    public DisciplinaDTO salvar(DisciplinaDTO disciplinaDTO) {
        Disciplina disciplina = DisciplinaMapper.toEntity(disciplinaDTO);

        disciplina.getProfessores().clear();


        if (disciplinaDTO.getProfessorIds() != null && !disciplinaDTO.getProfessorIds().isEmpty()) {
            List<Professor> professores = professorRepository.findAllById(disciplinaDTO.getProfessorIds());
            disciplina.setProfessores(professores);
        }

        Disciplina disciplinaSalva = disciplinaRepository.save(disciplina);
        return DisciplinaMapper.toDTO(disciplinaSalva);
    }

    @Transactional(readOnly = true)
    public List<DisciplinaDTO> listarTodas() {
        return disciplinaRepository.findAll()
                .stream()
                .map(DisciplinaMapper::toDTO)
                .collect(Collectors.toList());
    }
  
    @Transactional(readOnly = true)
    public List<DisciplinaDTO> findByCursoId(Integer cursoId) {
        Curso curso = cursoRepository.findById(cursoId)
                .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado com o ID: " + cursoId));


        return disciplinaRepository.findByCurso(curso)
                .stream()
                .map(DisciplinaMapper::toDTO)
                .collect(Collectors.toList());
    }
}