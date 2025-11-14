package com.example.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@SuppressWarnings("serial")
@Entity
@Table(name = "TB_INSTRUMENTO")
public class Instrumento implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "O nome do instrumento é obrigatório.")
	@Column(name = "nome_instrumento", unique = true)
	private String nomeInstrumento;

	@NotBlank(message = "O tipo do instrumento é obrigatório.")
	private String tipo; // cordas, sopro, percussão, teclado etc.

	@NotBlank(message = "A marca é obrigatória.")
	private String marca;

	@NotBlank(message = "O modelo é obrigatório.")
	private String modelo;

	@NotBlank(message = "O estado de conservação é obrigatório.")
	@Column(name = "estado_conservacao")
	private String estado; // novo, bom, manutenção necessária
	
	// --- RELACIONAMENTO N:1 COM PROFESSOR ---
	@ManyToOne
	@JoinColumn(name = "professor_id", nullable = false)
	private Professor professor;

	// --- Construtores ---
	public Instrumento() {
		// Construtor padrão JPA
	}

	public Instrumento(String nomeInstrumento, String tipo, String marca, String modelo, String estado) {
		this.nomeInstrumento = nomeInstrumento;
		this.tipo = tipo;
		this.marca = marca;
		this.modelo = modelo;
		this.estado = estado;
	}

	// --- Getters e Setters ---

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNomeInstrumento() {
		return nomeInstrumento;
	}

	public void setNomeInstrumento(String nomeInstrumento) {
		this.nomeInstrumento = nomeInstrumento;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
    
    public Professor getProfessor() {
		return professor;
	}

	public void setProfessor(Professor professor) {
		this.professor = professor;
	}
}