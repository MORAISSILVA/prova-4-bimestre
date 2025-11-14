package com.example.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Instrumento;
import com.example.repository.InstrumentoRepository;

@Service
public class InstrumentoService {

    @Autowired
    protected InstrumentoRepository instrumentoRepository;

    /**
     * Lista todos os instrumentos.
     */
    public List<Instrumento> findAll() {
        return instrumentoRepository.findAll();
    }

    /**
     * Busca um instrumento pelo seu ID.
     */
    public Optional<Instrumento> findById(Long id) {
        return instrumentoRepository.findById(id);
    }

    /**
     * Salva ou atualiza um instrumento.
     */
    public Instrumento save(Instrumento instrumento) {
        return instrumentoRepository.save(instrumento);
    }

    /**
     * Exclui um instrumento pelo seu ID.
     */
    public void deleteById(Long id) {
        instrumentoRepository.deleteById(id);
    }
}