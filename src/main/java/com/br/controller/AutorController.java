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
@RequestMapping("/cautor/")
@CrossOrigin(origins="*")
public class AutorController {

    @Autowired
    private AutorRepository arep;

    // LISTAR AUTOR
    @GetMapping("/autor")
    public List<Autor> listar() {
    	
    	// Busca todos os autores ordenados pelo código (do maior para o menor)
        return this.arep.findAll(Sort.by(Sort.Direction.DESC, "codigo"));
    }

    // CONSULTAR: busca um autor pelo id
    @GetMapping("/autor/{id}")
    public ResponseEntity<Autor> consultar(@PathVariable Long id) {

    	// Procura o autor, se não encontrar mostra erro
        Autor autor = this.arep.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Autor nao encontrado."));

        return ResponseEntity.ok(autor);
    }

    // INSERIR: adiciona um novo autor
    @PostMapping("/autor")
    public Autor inserir(@RequestBody Autor autor) {
        return this.arep.save(autor);
    }

    // ALTERAR: atualiza um autor existente
    @PutMapping("/autor/{id}")
    public ResponseEntity<Autor> alterar(@PathVariable Long id, @RequestBody Autor dadosNovos) {

    	// Busca o autor no banco
        Autor autor = arep.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Autor nao encontrado."));

     // Atualiza os dados
        autor.setCodigo(dadosNovos.getCodigo());
        autor.setNome(dadosNovos.getNome());
        autor.setQuantidadeLivros(dadosNovos.getQuantidadeLivros());

        // Atualização salva
        Autor atualizado = arep.save(autor);

        return ResponseEntity.ok(atualizado);
    }

    // EXCLUIR: remove um autor
    @DeleteMapping("/autor/{id}")
    public ResponseEntity<Map<String, Boolean>> excluir(@PathVariable Long id) {

    	// Verifica se o autor existe
        Autor autor = arep.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Autor nao encontrado."));

     // Deleta o autor
        arep.delete(autor);

     // Retorna mensagem de confirmação
        Map<String, Boolean> resposta = new HashMap<>();
        resposta.put("Autor Excluido!", true);

        return ResponseEntity.ok(resposta);
    }

}