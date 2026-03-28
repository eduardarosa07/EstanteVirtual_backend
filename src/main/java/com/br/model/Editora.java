package com.br.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name="editora")

public class Editora {
	
	// Atributos: codigo, nome, quantidadeLivros, site, ativa

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long codigo;

	@Column(name="nome")
	private String nome;

	@Column(name="quantidadelivros")
	private int quantidadeLivros;    // quantidade de livros publicados pela editora

	@Column(name="site")
	private String site;

	@Column(name="ativa")
	private boolean ativa;        // se a editora está ativa ou não

	// Construtor padrão
	public Editora() {
		super();
	}

	// Construtor completo
	public Editora(Long codigo, String nome, int quantidadeLivros, String site, boolean ativa) {
		super();
		this.codigo = codigo;
		this.nome = nome;
		this.quantidadeLivros = quantidadeLivros;
		this.site = site;
		this.ativa = ativa;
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

	public String getSite() {
		return site;
	}

	public void setSite(String site) {
		this.site = site;
	}

	public boolean isAtiva() {
		return ativa;
	}

	public void setAtiva(boolean ativa) {
		this.ativa = ativa;
	}

}