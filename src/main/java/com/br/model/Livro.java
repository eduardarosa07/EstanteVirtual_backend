package com.br.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name="livro")

public class Livro{
	
	//// Atributos: codigo, titulo, genero, autor, anoPublicacao, paginas, estrelas

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long codigo;
	
	@Column(name="titulo")
	private String titulo;  // nome do livro

	@Column(name="genero")
	private String genero;   // fantasia, romance...

	@Column(name="autor")
	private String autor;
	
	@Column(name="anopublicacao")
	private int anoPublicacao;

	@Column(name="paginas")
	private int paginas;

	
	@Column(name="estrela")
	private int estrela;   // avaliação do livro (1 a 5 estrelas)

	// Construtor padrão
	public Livro() {
		super();
	}

	// Construtor completo
	public Livro(Long codigo, String titulo, String genero, String autor, int anoPublicacao, int paginas, int estrela) {
		super();
		this.codigo = codigo;
		this.titulo = titulo;
		this.genero = genero;
		this.autor = autor;
		this.anoPublicacao = anoPublicacao;
		this.paginas = paginas;
		this.estrela = estrela;
	}

	// GETS E SETS

	public Long getCodigo() {
		return codigo;
	}

	public void setCodigo(Long codigo) {
		this.codigo = codigo;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getAnoPublicacao() {
		return anoPublicacao;
	}

	public void setAnoPublicacao(int anoPublicacao) {
		this.anoPublicacao = anoPublicacao;
	}

	public int getPaginas() {
		return paginas;
	}

	public void setPaginas(int paginas) {
		this.paginas = paginas;
	}

	public int getEstrela() {
		return estrela;
	}

	public void setEstrela(int estrela) {
		this.estrela = estrela;
	}

}