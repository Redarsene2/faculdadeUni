package com.exemplo.faculdadeuni.controller;

import com.exemplo.faculdadeuni.dto.DisciplinaDTO;
import com.exemplo.faculdadeuni.dto.ProfessorDTO; 
import com.exemplo.faculdadeuni.service.DisciplinaService;
import com.exemplo.faculdadeuni.service.ProfessorService; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable; 
import org.springframework.web.bind.annotation.ResponseBody; 

import java.util.List;

@Controller
@RequestMapping("/disciplinas")
public class DisciplinaController {

    @Autowired
    private DisciplinaService disciplinaService;

    @Autowired
    private ProfessorService professorService; 

    // Este método renderiza a página HTML de cadastro de disciplina
    @GetMapping("/novo")
    public String exibirFormularioCadastro(Model model) {
        model.addAttribute("disciplinaDTO", new DisciplinaDTO());

        List<ProfessorDTO> professores = professorService.listarTodos();
        model.addAttribute("listaTodosProfessores", professores);

        return "disciplina";
    }

    @PostMapping("/cadastrar")
    public String cadastrarDisciplina(@ModelAttribute("disciplinaDTO") DisciplinaDTO disciplinaDTO) {
        disciplinaService.salvar(disciplinaDTO);
        return "redirect:/disciplinas/novo?sucesso";
    }
    

    @GetMapping("/por-curso/{cursoId}")
    @ResponseBody
    public List<DisciplinaDTO> getDisciplinasPorCurso(@PathVariable Integer cursoId) {
        return disciplinaService.findByCursoId(cursoId);
    }

}