package com.florir.controller;

import com.florir.model.EntradaEstoque;
import com.florir.service.EntradaEstoqueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/estoque")
public class EntradaEstoqueController {

    @Autowired
    private EntradaEstoqueService service;

    // POST /estoque/entrada — registra chegada de mercadoria e atualiza estoque
    @PostMapping("/entrada")
    public EntradaEstoque registrar(@RequestBody EntradaEstoque entrada) {
        return service.registrarEntrada(entrada);
    }
}