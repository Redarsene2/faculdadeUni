package com.exemplo.faculdadeuni.controller;

import com.exemplo.faculdadeuni.dto.ProfessorDTO;
import com.exemplo.faculdadeuni.service.ProfessorService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/professores")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    @GetMapping("/novo")
    public String exibirFormularioCadastro(Model model) {
        model.addAttribute("professorDTO", new ProfessorDTO());
        return "professor";
    }

    @PostMapping("/cadastrar")
    public String cadastrarProfessor(@ModelAttribute("professorDTO") ProfessorDTO professorDTO) {
        professorService.salvar(professorDTO);
        return "redirect:/professores/novo?sucesso";
    }
    @GetMapping("/por-disciplina/{disciplinaId}")
    @ResponseBody
    public List<ProfessorDTO> getProfessoresPorDisciplina(@PathVariable Integer disciplinaId) {
        return professorService.findByDisciplinaId(disciplinaId);
    }
    @PostMapping("/excluir/{matricula}")
    public String excluirProfessor(@PathVariable Integer matricula) {
        professorService.deletar(matricula);
        return "redirect:/professores/listar"; 
    }
    @GetMapping("/editar/{matricula}")
    public String exibirFormularioEdicao(@PathVariable Integer matricula, Model model) {
        ProfessorDTO professorDTO = professorService.buscarPorId(matricula);
        model.addAttribute("professorDTO", professorDTO);
        return "editar-professor"; 
    }
    @PostMapping("/atualizar/{matricula}")
    public String atualizarProfessor(@PathVariable Integer matricula,
                                     @Valid @ModelAttribute("professorDTO") ProfessorDTO professorDTO,
                                     BindingResult bindingResult) {
        
        // Validação de campos em branco
        if (bindingResult.hasErrors()) {
            // Se houver erro, a matrícula original não está no DTO, então precisamos adicioná-la de volta
            // para que a action do formulário funcione ao recarregar a página.
            professorDTO.setMatricula(matricula); 
            return "editar-professor"; // Volta para o formulário de edição
        }

        professorService.atualizar(matricula, professorDTO);
        return "redirect:/professores/listar";
    }
    @GetMapping("/listar")
    public String listarProfessores(Model model) {
        List<ProfessorDTO> professores = professorService.listarTodos();
        model.addAttribute("listaDeProfessores", professores);
        return "lista-professores"; // Nome do novo arquivo HTML
    }
}