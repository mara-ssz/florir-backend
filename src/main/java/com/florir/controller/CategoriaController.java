package com.florir.controller;

import com.florir.model.Categoria;
import com.florir.service.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// @RestController indica que essa classe recebe e responde requisições HTTP
// @CrossOrigin libera o acesso do React (localhost:5173) para o Spring (localhost:8080)
// @RequestMapping define o caminho base de todos os endpoints dessa classe
@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService service;

    // GET /categorias — lista todas as categorias
    @GetMapping
    public List<Categoria> listar() {
        return service.listarTodas();
    }

    // POST /categorias — cria uma nova categoria
    // @RequestBody pega o JSON que o React enviou e transforma em objeto Java
    @PostMapping
    public Categoria criar(@RequestBody Categoria categoria) {
        return service.salvar(categoria);
    }

    // DELETE /categorias/1 — deleta a categoria de id 1
    // @PathVariable pega o valor que veio na URL
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Integer id) {
        service.deletar(id);
    }
}