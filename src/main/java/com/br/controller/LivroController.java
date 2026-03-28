package com.br.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.br.exception.ResourceNotFoundException;
import com.br.model.*;
import com.br.repository.LivroRepository;

@RestController 
@RequestMapping("/clivro/") 
@CrossOrigin(origins="*") 
public class LivroController {
	
	@Autowired
	private LivroRepository lrep;
	

	// 1. LISTAR TODOS OS LIVROS
	@GetMapping("/livro")
	public List<Livro> listar(){
		return lrep.findAll(Sort.by(Sort.Direction.DESC, "codigo"));
	}
	

	// 2. CONSULTAR: busca um livro pelo ID
	@GetMapping("/livro/{id}")
	public ResponseEntity<Livro> consultar(@PathVariable Long id) {
		
		// Procura o livro, se não encontrar mostra erro
		Livro livro = lrep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Livro nao encontrado."));
			
		return ResponseEntity.ok(livro);
	}
	
	
	// 3. INSERIR: adiciona um novo livro
	@PostMapping("/livro")
	public Livro incluir(@RequestBody Livro livro) {
		return lrep.save(livro);
	}
	
	
	// 4. EXCLUIR
	@DeleteMapping("/livro/{id}")
	public ResponseEntity<Map<String, Boolean>> excluir(@PathVariable Long id) {
		
		// Verifica se o livro existe
		Livro livro = lrep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Livro nao encontrado."));
		
		// Deleta o livro
		lrep.delete(livro);
		
		// Retorna mensagem de confirmação
		Map<String, Boolean> resposta = new HashMap<>();
		resposta.put("Livro Excluido!", true);
		
		return ResponseEntity.ok(resposta);
	}
	
	
	// 5. ALTERAR: atualiza um livro existente
	@PutMapping("/livro/{id}")
	public ResponseEntity<Livro> alterar(@PathVariable Long id, @RequestBody Livro livro) {
		
		// Busca o livro no banco
		Livro l = lrep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Livro nao encontrado."));
		
		// Atualiza os dados
		l.setCodigo(livro.getCodigo());
		l.setTitulo(livro.getTitulo());
		l.setGenero(livro.getGenero());
		l.setAutor(livro.getAutor());
		l.setAnoPublicacao(livro.getAnoPublicacao());
		l.setPaginas(livro.getPaginas());
		l.setEstrela(livro.getEstrela()); 
		
		// Atualização salva
		Livro atualizado = lrep.save(l);
			
		return ResponseEntity.ok(atualizado);
	}

}