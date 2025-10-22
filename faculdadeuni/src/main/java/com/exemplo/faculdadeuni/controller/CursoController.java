package com.exemplo.faculdadeuni.controller;

import com.exemplo.faculdadeuni.dto.CursoDTO;
import com.exemplo.faculdadeuni.dto.DisciplinaDTO; 
import com.exemplo.faculdadeuni.service.CursoService;
import com.exemplo.faculdadeuni.service.DisciplinaService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @Autowired
    private DisciplinaService disciplinaService; 

    @GetMapping("/novo")
    public String exibirFormularioCadastro(Model model) {
        model.addAttribute("cursoDTO", new CursoDTO());

        List<DisciplinaDTO> disciplinas = disciplinaService.listarTodas();
        model.addAttribute("listaTodasDisciplinas", disciplinas);

        return "curso";
    }

    @PostMapping("/cadastrar")
    public String cadastrarCurso(@ModelAttribute("cursoDTO") CursoDTO cursoDTO) {
        cursoService.salvar(cursoDTO);
        return "redirect:/cursos/novo?sucesso";
    }
    @GetMapping("/listar")
    public String listarCursos(Model model) {
        List<CursoDTO> cursos = cursoService.listarTodos();
        model.addAttribute("listaDeCursos", cursos);
        return "lista-cursos"; 
    }
    @PostMapping("/excluir/{id}")
    public String excluirCurso(@PathVariable Integer id) {
        cursoService.deletar(id);
        return "redirect:/cursos/listar";
    }
    @GetMapping("/editar/{id}")
    public String exibirFormularioEdicao(@PathVariable Integer id, Model model) {
        // Busca o curso a ser editado
        CursoDTO cursoDTO = cursoService.buscarPorId(id);
        model.addAttribute("cursoDTO", cursoDTO);
        
        // Também precisa carregar todas as disciplinas disponíveis para a caixa de seleção
        List<DisciplinaDTO> disciplinas = disciplinaService.listarTodas();
        model.addAttribute("listaTodasDisciplinas", disciplinas);

        return "editar-curso"; // Nome do novo arquivo HTML de edição
    }

    // Método para PROCESSAR a atualização
    @PostMapping("/atualizar/{id}")
    public String atualizarCurso(@PathVariable Integer id,
                                 @Valid @ModelAttribute("cursoDTO") CursoDTO cursoDTO,
                                 BindingResult bindingResult,
                                 Model model) {

        if (bindingResult.hasErrors()) {
            // Se houver erro, precisamos recarregar a lista de disciplinas
            List<DisciplinaDTO> disciplinas = disciplinaService.listarTodas();
            model.addAttribute("listaTodasDisciplinas", disciplinas);
            return "editar-curso";
        }

        cursoService.atualizar(id, cursoDTO);
        return "redirect:/cursos/listar";
    }
}