package com.example.controller;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDataIntegrityViolation(DataIntegrityViolationException ex, RedirectAttributes redirectAttributes) {
        // Friendly message when a DB constraint (FK) blocks deletion
        redirectAttributes.addFlashAttribute("mensagemErro", "Não é possível excluir um role que está associado a um usuário.");
        return "redirect:/role/list";
    }
}
