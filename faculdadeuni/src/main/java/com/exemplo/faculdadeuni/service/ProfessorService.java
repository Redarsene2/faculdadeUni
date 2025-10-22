package com.exemplo.faculdadeuni.service;

import com.exemplo.faculdadeuni.dto.ProfessorDTO;
import com.exemplo.faculdadeuni.mapper.ProfessorMapper;
import com.exemplo.faculdadeuni.model.Disciplina;
import com.exemplo.faculdadeuni.model.Professor;
import com.exemplo.faculdadeuni.repository.ProfessorRepository;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfessorService {

    @Autowired
    private ProfessorRepository professorRepository;
    
    

    @Transactional
    public ProfessorDTO salvar(ProfessorDTO professorDTO) {
        Professor professor = ProfessorMapper.toEntity(professorDTO);
        Professor professorSalvo = professorRepository.save(professor);
        return ProfessorMapper.toDTO(professorSalvo);
    }

    @Transactional(readOnly = true)
    public List<ProfessorDTO> listarTodos() {
        return professorRepository.findAll()
                .stream()
                .map(ProfessorMapper::toDTO)
                .collect(Collectors.toList());
    }
    @Transactional(readOnly = true)
    public List<ProfessorDTO> findByDisciplinaId(Integer disciplinaId) {
        return professorRepository.findByDisciplinaId(disciplinaId)
                .stream()
                .map(ProfessorMapper::toDTO)	
                .collect(Collectors.toList());
    }
 
    @Transactional(readOnly = true)
    public ProfessorDTO buscarPorId(Integer matricula) {
        return professorRepository.findById(matricula)
                .map(ProfessorMapper::toDTO) // Converte a entidade para DTO
                .orElseThrow(() -> new EntityNotFoundException("Professor com matrícula " + matricula + " não encontrado."));
    }

    @Transactional
    public ProfessorDTO atualizar(Integer matricula, ProfessorDTO professorDTO) {
        // Busca o professor existente no banco
        Professor professorExistente = professorRepository.findById(matricula)
                .orElseThrow(() -> new EntityNotFoundException("Professor com matrícula " + matricula + " não encontrado."));

        // Atualiza apenas os campos que podem ser modificados (neste caso, o nome)
        professorExistente.setNome(professorDTO.getNome());

        // Salva a entidade atualizada
        Professor professorSalvo = professorRepository.save(professorExistente);
        
        return ProfessorMapper.toDTO(professorSalvo);
    }
    @Transactional
    public void deletar(Integer matricula) {
        // 1. Busque a entidade Professor pelo ID.
        // É importante carregar a entidade para poder manipular suas associações.
        Professor professor = professorRepository.findById(matricula)
                .orElseThrow(() -> new EntityNotFoundException("Professor com matrícula " + matricula + " não encontrado."));

        // 2. Desfaça o relacionamento: remova este professor de todas as disciplinas que o contêm.
        // O JPA é inteligente o suficiente para atualizar a tabela intermediária.
        for (Disciplina disciplina : professor.getDisciplinas()) {
            disciplina.getProfessores().remove(professor);
        }
        
        // 3. Agora que o professor não tem mais "filhos" na tabela 'disciplina_professor',
        // podemos deletá-lo com segurança.
        professorRepository.delete(professor);
    }

}