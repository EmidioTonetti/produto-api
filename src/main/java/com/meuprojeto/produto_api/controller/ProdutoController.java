/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.meuprojeto.produto_api.controller;

import com.meuprojeto.produto_api.model.Produto;
import com.meuprojeto.produto_api.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

/**
 *
 * @author Emidio Tonetti
 */
@RestController
@RequestMapping("/api/produtos")
@CrossOrigin(origins = "*")
public class ProdutoController {

    private final ProdutoRepository repository;

    public ProdutoController(ProdutoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Produto> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Produto> criar(@Valid @RequestBody Produto produto) {
        Produto novo = repository.save(produto);
        return ResponseEntity.ok(novo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(@PathVariable Long id, @Valid @RequestBody Produto produto) {
        return repository.findById(id)
                .map(p -> {
                    produto.setId(p.getId());
                    Produto atualizado = repository.save(produto);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Produto> atualizarParcial(@PathVariable Long id, @RequestBody Produto produtoParcial) {
        return repository.findById(id)
                .map(produtoExistente -> {
                    // Só atualiza os campos enviados (não nulos)
                    if (produtoParcial.getName() != null) {
                        produtoExistente.setName(produtoParcial.getName());
                    }
                    if (produtoParcial.getDescription()!= null) {
                        produtoExistente.setDescription(produtoParcial.getDescription());
                    }
                    if (produtoParcial.getPrice()!= null) {
                        produtoExistente.setPrice(produtoParcial.getPrice());
                    }
                    if (produtoParcial.getQuantity()!= null) {
                        produtoExistente.setQuantity(produtoParcial.getQuantity());
                    }

                    Produto atualizado = repository.save(produtoExistente);
                    return ResponseEntity.ok(atualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletar(@PathVariable Long id) {
        return repository.findById(id)
                .map(p -> {
                    repository.delete(p);
                    return ResponseEntity.noContent().build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
