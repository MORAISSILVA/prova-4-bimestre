package com.example.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Aula;
import com.example.repository.AulaRepository;


@Service
public class AulaService {

    @Autowired
    protected AulaRepository aulaRepository;

    public List<Aula> findAll() {
        return aulaRepository.findAll();
    }

    // Este método é essencial para o findById no Controller
    public Optional<Aula> findById(Long id) {
        return aulaRepository.findById(id);
    }

    // Este método é essencial para o save no Controller
    public Aula save(Aula aula) {
        return aulaRepository.save(aula);
    }

    // Este método é essencial para o deleteById no Controller
    public void deleteById(Long id) {
        aulaRepository.deleteById(id);
    }
}