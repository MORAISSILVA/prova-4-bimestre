package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Professor;
import com.example.repository.ProfessorRepository;


@Service
public class ProfessorService {

    @Autowired
    protected ProfessorRepository professorRepository;

    /**
     * Lista todos os professores.
     */
    public List<Professor> findAll() {
        return professorRepository.findAll();
    }

    /**
     * Busca um professor pelo seu ID.
     */
    public Optional<Professor> findById(Long id) {
        return professorRepository.findById(id);
    }

    /**
     * Salva ou atualiza um professor.
     */
    public Professor save(Professor professor) {
        return professorRepository.save(professor);
    }

    /**
     * Exclui um professor pelo seu ID.
     */
    public void deleteById(Long id) {
        professorRepository.deleteById(id);
    }
}