package com.example.controller;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.entity.Aula;
import com.example.service.AulaService;
import com.example.entity.Professor; 
import com.example.service.ProfessorService;

@Controller
@RequestMapping("/aula")
public class AulaController {

    @Autowired
    private AulaService aulaService;

    @Autowired
    private ProfessorService professorService; // added to load managed Professor instances

    // --- Rota 1: Listagem (Mapeia para aulaList.html) ---
    @GetMapping("/list")
    public String listAulas(Model model) {
        model.addAttribute("aulas", aulaService.findAll());
        return "aulaList"; 
    }

    // --- Rota 2: Formulário para Nova Aula (Mapeia para cadastrarAula.html) ---
    @GetMapping("/form")
    public String formAula(Model model) {
        // Envia um objeto Aula vazio para o formulário
        model.addAttribute("aula", new Aula());
        // Add list of professors for the select dropdown
        model.addAttribute("professores", professorService.findAll());
        return "cadastrarAula"; 
    }

    // --- Rota 3: Edição (Carrega dados para cadastrarAula.html) ---
    @GetMapping("/edit/{id}")
    public String editAula(@PathVariable Long id, Model model) {
        Optional<Aula> a = aulaService.findById(id);
        if (a.isPresent()) {
            model.addAttribute("aula", a.get());
            // Add list of professors for the select dropdown
            model.addAttribute("professores", professorService.findAll());
            return "cadastrarAula";
        }
        model.addAttribute("mensagemErro", "Aula não encontrada.");
        return "redirect:/aula/list"; // Redireciona para a lista
    }

    // --- Rota 4: Salvar (Novo ou Edição) ---
    @PostMapping("/save")
    public String saveAula(@ModelAttribute Aula aula, Model model) {
        
        // Lógica de tratamento de relacionamento: 
        // Se o professor.id não foi preenchido, garantimos que o objeto Professor não será persistido com ID nulo
        if (aula.getProfessor() != null && aula.getProfessor().getId() == null) {
             aula.setProfessor(null); 
        }

        // If the form submitted a professor with an existing id, load the managed Professor
        if (aula.getProfessor() != null && aula.getProfessor().getId() != null) {
            Optional<Professor> managed = professorService.findById(aula.getProfessor().getId());
            if (managed.isPresent()) {
                aula.setProfessor(managed.get());
            } else {
                // professor id was provided but not found in DB => clear relationship to avoid errors
                aula.setProfessor(null);
            }
        }

        aulaService.save(aula); 
        model.addAttribute("mensagemSucesso", "Aula salva com sucesso!");
        return "redirect:/aula/list"; // Padrão Post/Redirect/Get
    }

    // --- Rota 5: Exclusão ---
    @GetMapping("/delete/{id}")
    public String deleteAula(@PathVariable Long id, Model model) {
        aulaService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Aula deletada com sucesso!");
        return "redirect:/aula/list"; 
    }
}