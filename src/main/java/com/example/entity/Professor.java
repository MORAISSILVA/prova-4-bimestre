package com.example.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.format.annotation.DateTimeFormat;

@SuppressWarnings("serial")
@Entity
@Table(name = "TB_PROFESSOR")
public class Professor implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "O nome do professor é obrigatório.")
	private String nome;

	@NotBlank(message = "O email é obrigatório.")
	@Email(message = "Email inválido.")
	@Column(unique = true)
	private String email;

	@NotBlank(message = "O telefone é obrigatório.")
	private String telefone;

	@NotBlank(message = "A especialidade é obrigatória.")
	private String especialidade; // Ex: piano, violão, canto

	@NotNull(message = "A data de contratação é obrigatória.")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@Column(name = "data_contratacao")
	private LocalDate dataContratacao;
	
	
	// 1. Relacionamento 1:1 com Aula
		// Professor é o lado inverso (não possui a chave estrangeira).
		@OneToOne(mappedBy = "professor", cascade = CascadeType.ALL, orphanRemoval = true)
		private Aula aula;

		// 2. Relacionamento 1:N com Instrumento
		// MappedBy indica que a chave está na entidade Instrumento.
		@OneToMany(mappedBy = "professor", cascade = CascadeType.ALL, orphanRemoval = true)
		private List<Instrumento> instrumentos = new ArrayList<>();

	// --- Construtores ---
	public Professor() {
		// Construtor padrão JPA
	}

	public Professor(String nome, String email, String telefone, String especialidade, LocalDate dataContratacao) {
		this.nome = nome;
		this.email = email;
		this.telefone = telefone;
		this.especialidade = especialidade;
		this.dataContratacao = dataContratacao;
	}

	// --- Getters e Setters ---

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEspecialidade() {
		return especialidade;
	}

	public void setEspecialidade(String especialidade) {
		this.especialidade = especialidade;
	}

	public LocalDate getDataContratacao() {
		return dataContratacao;
	}

	public void setDataContratacao(LocalDate dataContratacao) {
		this.dataContratacao = dataContratacao;
	}
}