package com.florir.controller;

import com.florir.model.Produto;
import com.florir.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    // GET /produtos — lista todos os produtos ativos
    @GetMapping
    public List<Produto> listar() {
        return service.listarAtivos();
    }

    // GET /produtos/alertas — lista produtos com estoque abaixo do mínimo
    @GetMapping("/alertas")
    public List<Produto> alertasEstoque() {
        return service.listarEstoqueBaixo();
    }

    // POST /produtos — cria um novo produto
    @PostMapping
    public Produto criar(@RequestBody Produto produto) {
        return service.salvar(produto);
    }

    // PUT /produtos/1 — atualiza o produto de id 1
    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Integer id, @RequestBody Produto produto) {
        produto.setIdProduto(id);
        return service.salvar(produto);
    }

    // DELETE /produtos/1 — desativa o produto (soft delete)
    @DeleteMapping("/{id}")
    public Produto desativar(@PathVariable Integer id) {
        return service.desativar(id);
    }
}