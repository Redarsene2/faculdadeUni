package com.exemplo.faculdadeuni.service;

import com.exemplo.faculdadeuni.dto.AlunoDTO;
import com.exemplo.faculdadeuni.mapper.AlunoMapper;
import com.exemplo.faculdadeuni.model.Aluno;
import com.exemplo.faculdadeuni.model.Curso;
import com.exemplo.faculdadeuni.model.Disciplina;
import com.exemplo.faculdadeuni.model.Endereco;
import com.exemplo.faculdadeuni.repository.AlunoRepository;
import com.exemplo.faculdadeuni.repository.CursoRepository;
import com.exemplo.faculdadeuni.repository.DisciplinaRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private DisciplinaRepository disciplinaRepository;
    
    @Transactional
    public AlunoDTO salvar(AlunoDTO alunoDTO) {
        Aluno aluno = AlunoMapper.toEntity(alunoDTO);

        Curso curso = cursoRepository.findById(alunoDTO.getCursoId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Curso com ID " + alunoDTO.getCursoId() + " não encontrado."
                ));
        if (alunoDTO.getDisciplinaId() != null) {
            Disciplina disciplina = disciplinaRepository.findById(alunoDTO.getDisciplinaId())
                .orElseThrow(() -> new EntityNotFoundException("Disciplina não encontrada."));
            aluno.setDisciplina(disciplina);
        }


        aluno.setCurso(curso);
        Aluno alunoSalvo = alunoRepository.save(aluno);

        return AlunoMapper.toDTO(alunoSalvo);
    }

    @Transactional(readOnly = true)
    public List<AlunoDTO> listarTodos() {
        return alunoRepository.findAll()
                .stream()
                .map(AlunoMapper::toDTO)
                .collect(Collectors.toList());
    }
    @Transactional
    public void deletar(Integer matricula) {
        if (!alunoRepository.existsById(matricula)) {
            throw new EntityNotFoundException("Aluno com matrícula " + matricula + " não encontrado.");
        }
        alunoRepository.deleteById(matricula);
    }
    @Transactional(readOnly = true)
    public AlunoDTO buscarPorId(Integer matricula) {
        return alunoRepository.findById(matricula)
                .map(AlunoMapper::toDTO)
                .orElseThrow(() -> new EntityNotFoundException("Aluno com matrícula " + matricula + " não encontrado."));
    }

    @Transactional
    public AlunoDTO atualizar(Integer matricula, AlunoDTO alunoDTO) {
        // Busca o aluno e seu endereço no banco
        Aluno alunoExistente = alunoRepository.findById(matricula)
                .orElseThrow(() -> new EntityNotFoundException("Aluno com matrícula " + matricula + " não encontrado."));

        // Atualiza os dados do aluno
        alunoExistente.setNome(alunoDTO.getNome());

        // Atualiza os dados do endereço
        Endereco endereco = alunoExistente.getEndereco();
        endereco.setRua(alunoDTO.getRua());
        endereco.setNumero(alunoDTO.getNumero());
        endereco.setComplemento(alunoDTO.getComplemento());
        endereco.setCep(alunoDTO.getCep());
        endereco.setCidade(alunoDTO.getCidade());
        endereco.setEstado(alunoDTO.getEstado());
        
        if (alunoDTO.getDisciplinaId() != null) {
            Disciplina disciplina = disciplinaRepository.findById(alunoDTO.getDisciplinaId())
               .orElseThrow(() -> new EntityNotFoundException("Disciplina não encontrada."));
           alunoExistente.setDisciplina(disciplina);
       } else {
           alunoExistente.setDisciplina(null); // Permite desassociar uma disciplina
       }
        
        // Atualiza o curso
        Curso curso = cursoRepository.findById(alunoDTO.getCursoId())
                    .orElseThrow(() -> new EntityNotFoundException("Curso não encontrado."));
        alunoExistente.setCurso(curso);
        Aluno alunoSalvo = alunoRepository.save(alunoExistente);
        return AlunoMapper.toDTO(alunoSalvo);
    }
}
