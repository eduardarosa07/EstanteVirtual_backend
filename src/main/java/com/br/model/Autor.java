package com.br.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name="autor")

public class Autor {
	
	// Atributos: codigo, nome, quantidadeLivros

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long codigo;

	@Column(name="nome")
	private String nome;

	@Column(name="quantidadelivros")
	private int quantidadeLivros;       // quantidade de livros escritos

	// Construtor padrão
	public Autor() {
		super();
	}

	// Construtor completo
	public Autor(Long codigo, String nome, int quantidadeLivros) {
		super();
		this.codigo = codigo;
		this.nome = nome;
		this.quantidadeLivros = quantidadeLivros;
	}

	
	// GETS E SETS

	public Long getCodigo() {
		return codigo;
	}

	public void setCodigo(Long codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getQuantidadeLivros() {
		return quantidadeLivros;
	}

	public void setQuantidadeLivros(int quantidadeLivros) {
		this.quantidadeLivros = quantidadeLivros;
	}

}