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
import com.br.repository.*;

@RestController
@RequestMapping("/ceditora/")
@CrossOrigin(origins="*")
public class EditoraController {

	@Autowired
	private EditoraRepository erep;

	// LISTAR
	@GetMapping("/editora")
	public List<Editora> listar(){
		// Busca todas as editoras ordenadas pelo código (do maior para o menor)
		return erep.findAll(Sort.by(Sort.Direction.DESC, "codigo"));
	}

	// CONSULTAR: busca uma editora pelo ID
	@GetMapping("/editora/{id}")
	public ResponseEntity<Editora> consultar(@PathVariable Long id) {
		
		// Procura pela editora, se não encontrar mostra erro
		Editora editora = erep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Editora nao encontrada."));
			
		return ResponseEntity.ok(editora);
	}

	// INSERIR: adiciona nova editora
	@PostMapping("/editora")
	public Editora incluir(@RequestBody Editora editora) {
		return erep.save(editora);
	}

	// EXCLUIR: remove uma  editora
	@DeleteMapping("/editora/{id}")
	public ResponseEntity<Map<String, Boolean>> excluir(@PathVariable Long id) {
		
		//verifica se editora existe
		Editora editora = erep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Editora nao encontrada."));
		
		//deleta editora
		erep.delete(editora);
		
		// retorna mensagem de confirmação 
		Map<String, Boolean> resposta = new HashMap<>();
		resposta.put("Editora Excluida!", true);
		
		return ResponseEntity.ok(resposta);
	}

	// ALTERAR: atualiza uma editora existente
	@PutMapping("/editora/{id}")
	public ResponseEntity<Editora> alterar(@PathVariable Long id, @RequestBody Editora editora) {
		
		//busca editora no banco
		Editora e = erep.findById(id).orElseThrow(()->
		new ResourceNotFoundException("Editora nao encontrada."));
		
		//atualiza os dados
		e.setCodigo(editora.getCodigo());
		e.setNome(editora.getNome());
		e.setQuantidadeLivros(editora.getQuantidadeLivros());
		e.setSite(editora.getSite());
		e.setAtiva(editora.isAtiva());
		
		//atualização salva
		Editora atualizado = erep.save(e);
			
		return ResponseEntity.ok(atualizado);
	}

}