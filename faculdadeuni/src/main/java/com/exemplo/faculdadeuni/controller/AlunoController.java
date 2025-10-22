package com.exemplo.faculdadeuni.controller;

import com.exemplo.faculdadeuni.dto.AlunoDTO;
import com.exemplo.faculdadeuni.dto.CursoDTO;
import com.exemplo.faculdadeuni.service.AlunoService;
import com.exemplo.faculdadeuni.service.CursoService;
import jakarta.validation.Valid; // <-- 1. IMPORTAR A ANOTAÇÃO @Valid
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult; // <-- 2. IMPORTAR O BindingResult
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/alunos")
public class AlunoController {

    @Autowired
    private CursoService cursoService;
    
    @Autowired
    private AlunoService alunoService; 

    @GetMapping("/novo")
    public String exibirFormularioCadastro(Model model) {
        model.addAttribute("alunoDTO", new AlunoDTO());
        List<CursoDTO> cursos = cursoService.listarTodos();
        model.addAttribute("listaDeCursos", cursos);

        return "aluno";
    }

    @PostMapping("/cadastrar")
    public String cadastrarAluno(@Valid @ModelAttribute("alunoDTO") AlunoDTO alunoDTO, 
                                 BindingResult bindingResult, 
                                 Model model) {
      

        if (bindingResult.hasErrors()) {
            List<CursoDTO> cursos = cursoService.listarTodos();
            model.addAttribute("listaDeCursos", cursos);

            return "aluno"; 
        }
        
        alunoService.salvar(alunoDTO);

        return "redirect:/alunos/novo?sucesso";
    }
    @GetMapping("/listar")
    public String listarAlunos(Model model) {
        List<AlunoDTO> alunos = alunoService.listarTodos();
        model.addAttribute("listaDeAlunos", alunos);
        return "lista-alunos"; // Nome do novo arquivo HTML
    }
    @PostMapping("/excluir/{matricula}")
    public String excluirAluno(@PathVariable Integer matricula) {
        alunoService.deletar(matricula);
        return "redirect:/alunos/listar";
    }
    @GetMapping("/editar/{matricula}")
    public String exibirFormularioEdicao(@PathVariable Integer matricula, Model model) {
        // Busca o aluno a ser editado
        AlunoDTO alunoDTO = alunoService.buscarPorId(matricula);
        model.addAttribute("alunoDTO", alunoDTO);
        
        // Também precisa carregar a lista de cursos para o dropdown
        List<CursoDTO> cursos = cursoService.listarTodos();
        model.addAttribute("listaDeCursos", cursos);

        return "editar-aluno";
    }

    // Método para PROCESSAR a atualização
    @PostMapping("/atualizar/{matricula}")
    public String atualizarAluno(@PathVariable Integer matricula,
                                 @Valid @ModelAttribute("alunoDTO") AlunoDTO alunoDTO,
                                 BindingResult bindingResult,
                                 Model model) {

        if (bindingResult.hasErrors()) {
            // Recarrega a lista de cursos em caso de erro
            List<CursoDTO> cursos = cursoService.listarTodos();
            model.addAttribute("listaDeCursos", cursos);
            // Garante que a matrícula seja mantida no DTO para a action do formulário
            alunoDTO.setMatricula(matricula); 
            return "editar-aluno";
        }

        alunoService.atualizar(matricula, alunoDTO);
        return "redirect:/alunos/listar";
    }
}