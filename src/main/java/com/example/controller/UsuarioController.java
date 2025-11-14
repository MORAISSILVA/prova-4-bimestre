package com.example.controller;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.entity.Usuario;
import com.example.entity.Role;
import com.example.service.UsuarioService;
import com.example.service.RoleService;

@Controller
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private RoleService roleService;

    // --- LISTAGEM ---
    @GetMapping("/list")
    public String listUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioService.findAll());
        return "usuarioList";
    }

    // --- FORM NOVO ---
    @GetMapping("/form")
    public String formUsuario(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("roles", roleService.findAll());
        return "cadastrarUsuario";
    }

    // --- FORM EDITAR ---
    @GetMapping("/edit/{id}")
    public String editUsuario(@PathVariable Long id, Model model) {
        Optional<Usuario> usuario = usuarioService.findById(id);
        if (usuario.isPresent()) {
            model.addAttribute("usuario", usuario.get());
            model.addAttribute("roles", roleService.findAll());
            return "cadastrarUsuario";
        }
        model.addAttribute("mensagemErro", "Usuário não encontrado.");
        return "redirect:/usuario/list";
    }

    // --- SALVAR ---
    @PostMapping("/save")
    public String saveUsuario(@ModelAttribute Usuario usuario, Model model) {

        // Verifica se veio alguma role do formulário
        if (usuario.getRoles() == null || usuario.getRoles().isEmpty()) {
            usuario.setRoles(new HashSet<>()); // sem roles
        } else {
            // Carregar roles corretas do BD
            Set<Role> rolesGerenciadas = new HashSet<>();

            for (Role r : usuario.getRoles()) {
                if (r.getId() != null) {
                    Optional<Role> roleBD = roleService.findById(r.getId());
                    roleBD.ifPresent(rolesGerenciadas::add);
                }
            }

            usuario.setRoles(rolesGerenciadas);
        }

        usuarioService.save(usuario);
        return "redirect:/usuario/list";
    }

    // --- DELETAR ---
    @GetMapping("/delete/{id}")
    public String deleteUsuario(@PathVariable Long id, Model model) {
        usuarioService.deleteById(id);
        return "redirect:/usuario/list";
    }
}
