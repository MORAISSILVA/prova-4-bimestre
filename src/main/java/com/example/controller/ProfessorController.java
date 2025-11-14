package com.example.controller;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.entity.Professor;
import com.example.service.ProfessorService;

@Controller
@RequestMapping("/professor")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    // --- Rota 1: Listagem (Mapeia para professorList.html) ---
    @GetMapping("/list")
    public String listProfessores(Model model) {
        model.addAttribute("professores", professorService.findAll());
        return "professorList"; 
    }

    // --- Rota 2: Formulário para Novo Professor (Mapeia para cadastrarProfessor.html) ---
    @GetMapping("/form")
    public String formProfessor(Model model) {
        model.addAttribute("professor", new Professor());
        return "cadastrarProfessor.htm"; // changed to match actual template filename
    }

    // --- Rota 3: Edição (Carrega dados para cadastrarProfessor.html) ---
    @GetMapping("/edit/{id}")
    public String editProfessor(@PathVariable Long id, Model model) {
        Optional<Professor> p = professorService.findById(id);
        if (p.isPresent()) {
            model.addAttribute("professor", p.get());
            return "cadastrarProfessor.htm"; // changed to match actual template filename
        }
        model.addAttribute("mensagemErro", "Professor não encontrado.");
        return "redirect:/professor/list";
    }

    // --- Rota 4: Salvar (Novo ou Edição) ---
    @PostMapping("/save")
    public String saveProfessor(@ModelAttribute Professor professor, Model model) {
        // Define a data de contratação se for um novo registro (ID nulo) e a data estiver vazia
        if (professor.getId() == null && professor.getDataContratacao() == null) {
            professor.setDataContratacao(LocalDate.now());
        }
        
        professorService.save(professor);
        model.addAttribute("mensagemSucesso", "Professor salvo com sucesso!");
        return "redirect:/professor/list"; // Padrão Post/Redirect/Get
    }

    // --- Rota 5: Exclusão ---
    @GetMapping("/delete/{id}")
    public String deleteProfessor(@PathVariable Long id, Model model) {
        professorService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Professor deletado com sucesso!");
        return "redirect:/professor/list";
    }
}