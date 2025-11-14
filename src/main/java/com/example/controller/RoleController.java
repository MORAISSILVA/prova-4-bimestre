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

import com.example.entity.Role;
import com.example.service.RoleService;

@Controller
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    // --- Rota 1: Listagem ---
    @GetMapping("/list")
    public String listRoles(Model model) {
        model.addAttribute("roles", roleService.findAll());
        return "roleList";
    }

    // --- Rota 2: Formulário Novo ---
    @GetMapping("/form")
    public String formRole(Model model) {
        model.addAttribute("role", new Role());
        return "cadastrarRole";
    }

    // --- Rota 3: Editar ---
    @GetMapping("/edit/{id}")
    public String editRole(@PathVariable Long id, Model model) {
        Optional<Role> r = roleService.findById(id);
        if (r.isPresent()) {
            model.addAttribute("role", r.get());
            return "cadastrarRole";
        }
        model.addAttribute("mensagemErro", "Role não encontrada.");
        return "redirect:/role/list";
    }

    // --- Rota 4: Salvar ---
    @PostMapping("/save")
    public String saveRole(@ModelAttribute Role role, Model model) {
        roleService.save(role);
        model.addAttribute("mensagemSucesso", "Role salva com sucesso!");
        return "redirect:/role/list";
    }

    // --- Rota 5: Excluir ---
    @GetMapping("/delete/{id}")
    public String deleteRole(@PathVariable Long id, Model model) {
        roleService.deleteById(id);
        model.addAttribute("mensagemSucesso", "Role deletada com sucesso!");
        return "redirect:/role/list";
    }
}
