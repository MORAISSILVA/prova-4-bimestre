package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {

    /**
     * Mapeia a URL raiz e /home para a página inicial (index.html).
     */
    @GetMapping({"/", "/home"})
    public String index() {
        // Retorna o nome do template Thymeleaf a ser renderizado
        return "index";
    }
}