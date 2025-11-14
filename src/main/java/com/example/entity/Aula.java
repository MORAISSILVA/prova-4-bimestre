package com.example.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

@SuppressWarnings("serial")
@Entity
@Table(name = "TB_AULA")
public class Aula implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotNull(message = "A data e hora da aula são obrigatórias.")
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
	@Column(name = "data_hora")
	private LocalDateTime dataHora;

	@NotNull(message = "A duração é obrigatória.")
	@Min(value = 5, message = "A duração mínima da aula deve ser de 5 minutos.")
	@Column(name = "duracao_minutos")
	private Integer duracaoMinutos;

	@NotBlank(message = "O tipo da aula é obrigatório.")
	@Column(name = "tipo_aula")
	private String tipoAula;

	@NotBlank(message = "O nível da aula é obrigatório.")
	private String nivel;

	@NotBlank(message = "O status da aula é obrigatório.")
	private String status;
	
	// --- RELACIONAMENTO 1:1 COM PROFESSOR ---
	// Aula é a dona da chave estrangeira.
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "professor_id", unique = true)
	private Professor professor;

	// --- Construtores ---
	public Aula() {
		// Construtor padrão JPA
	}

	public Aula(LocalDateTime dataHora, Integer duracaoMinutos, String tipoAula, String nivel, String status) {
		this.dataHora = dataHora;
		this.duracaoMinutos = duracaoMinutos;
		this.tipoAula = tipoAula;
		this.nivel = nivel;
		this.status = status;
	}

	// --- Getters e Setters ---

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	public Integer getDuracaoMinutos() {
		return duracaoMinutos;
	}

	public void setDuracaoMinutos(Integer duracaoMinutos) {
		this.duracaoMinutos = duracaoMinutos;
	}

	public String getTipoAula() {
		return tipoAula;
	}

	public void setTipoAula(String tipoAula) {
		this.tipoAula = tipoAula;
	}

	public String getNivel() {
		return nivel;
	}

	public void setNivel(String nivel) {
		this.nivel = nivel;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	// --- GETTER E SETTER DO RELACIONAMENTO (CORREÇÃO FINAL) ---
	
	public Professor getProfessor() {
		return professor;
	}

	public void setProfessor(Professor professor) {
		this.professor = professor;
	}
}