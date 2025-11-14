package com.example.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.entity.Instrumento;
import com.example.service.InstrumentoService;
import com.example.entity.Professor; // Importado para manipulação de relacionamento

@Controller
@RequestMapping("/instrumento")
public class InstrumentoController {

    @Autowired
    private InstrumentoService instrumentoService;

    // --- Rota 1: Listagem (Mapeia para instrumentoList.html) ---
    @GetMapping("/list")
    public String listInstrumentos(Model model) {
        model.addAttribute("instrumentos", instrumentoService.findAll());
        return "instrumentoList"; 
    }

    // --- Rota 2: Formulário para Novo Instrumento (Mapeia para cadastrarInstrumento.html) ---
    @GetMapping("/form")
    public String formInstrumento(Model model) {
        model.addAttribute("instrumento", new Instrumento());
        return "cadastrarInstrumento";
    }

    // --- Rota 3: Edição (Carrega dados para cadastrarInstrumento.html) ---
    @GetMapping("/edit/{id}")
    public String editInstrumento(@PathVariable Long id, Model model) {
        Optional<Instrumento> i = instrumentoService.findById(id);
        if (i.isPresent()) {
            model.addAttribute("instrumento", i.get());
            return "cadastrarInstrumento";
        }
        model.addAttribute("mensagemErro", "Instrumento não encontrado.");
        return "redirect:/instrumento/list";
    }

    // --- Rota 4: Salvar (Novo ou Edição) ---
    @PostMapping("/save")
    public String saveInstrumento(@ModelAttribute Instrumento instrumento, Model model) {
        
        // Trata o relacionamento: Se o ID do professor vier vazio, define o professor como null
        if (instrumento.getProfessor() != null && instrumento.getProfessor().getId() == null) {
            instrumento.setProfessor(null);
        }
        
        instrumentoService.save(instrumento);
        model.addAttribute("mensagemSucesso", "Instrumento salvo com sucesso!");
        return "redirect:/instrumento/list";
    }

    // --- Rota 5: Exclusão ---
    @GetMapping("/delete/{id}")
    public String deleteInstrumento(@PathVariable Long id, Model model) {
        instrumentoService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Instrumento deletado com sucesso!");
        return "redirect:/instrumento/list";
    }
}