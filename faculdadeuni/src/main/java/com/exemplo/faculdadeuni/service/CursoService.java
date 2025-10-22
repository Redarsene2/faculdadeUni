package com.exemplo.faculdadeuni.service;

import com.exemplo.faculdadeuni.dto.CursoDTO;
import com.exemplo.faculdadeuni.mapper.CursoMapper;
import com.exemplo.faculdadeuni.model.Curso;
import com.exemplo.faculdadeuni.model.Disciplina;
import com.exemplo.faculdadeuni.repository.CursoRepository;
import com.exemplo.faculdadeuni.repository.DisciplinaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.exemplo.faculdadeuni.model.Aluno;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private DisciplinaRepository disciplinaRepository; 


    @Transactional
    public CursoDTO salvar(CursoDTO cursoDTO) {
        Curso curso = CursoMapper.toEntity(cursoDTO);


        curso.getDisciplinas().clear();


        if (cursoDTO.getDisciplinaIds() != null && !cursoDTO.getDisciplinaIds().isEmpty()) {
            List<Disciplina> disciplinas = disciplinaRepository.findAllById(cursoDTO.getDisciplinaIds());
            curso.setDisciplinas(disciplinas);
        }

        Curso cursoSalvo = cursoRepository.save(curso);
        return CursoMapper.toDTO(cursoSalvo);
    }


    @Transactional(readOnly = true)
    public List<CursoDTO> listarTodos() {
        return cursoRepository.findAll()
                .stream()
                .map(CursoMapper::toDTO)
                .collect(Collectors.toList());
    }


    public CursoDTO buscarPorId(Integer id) {
        Curso curso = cursoRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado com o ID: " + id));
        return CursoMapper.toDTO(curso);
    }
    @Transactional
    public void deletar(Integer id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curso com ID " + id + " não encontrado."));

        for (Aluno aluno : curso.getAlunos()) {
            aluno.setCurso(null);
        }

        curso.getDisciplinas().clear();
        cursoRepository.delete(curso);
    }
    @Transactional
    public CursoDTO atualizar(Integer id, CursoDTO cursoDTO) {
        // Busca o curso existente
        Curso cursoExistente = cursoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Curso com ID " + id + " não encontrado."));
        
        // Atualiza o nome
        cursoExistente.setNome(cursoDTO.getNome());
        
        // Limpa as disciplinas antigas para garantir que apenas as novas seleções permaneçam
        cursoExistente.getDisciplinas().clear();

        // Se novas disciplinas foram selecionadas, busca e as associa
        if (cursoDTO.getDisciplinaIds() != null && !cursoDTO.getDisciplinaIds().isEmpty()) {
            List<Disciplina> disciplinas = disciplinaRepository.findAllById(cursoDTO.getDisciplinaIds());
            cursoExistente.setDisciplinas(disciplinas);
        }

        // Salva as alterações
        Curso cursoSalvo = cursoRepository.save(cursoExistente);
        return CursoMapper.toDTO(cursoSalvo);
    }
}