package com.florir.controller;

import com.florir.model.Funcionario;
import com.florir.service.FuncionarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/auth")
public class FuncionarioController {

    @Autowired
    private FuncionarioService service;

    // POST /auth/login — recebe email e senha, devolve os dados do funcionário
    // Map<String, String> representa o JSON: { "email": "...", "senha": "..." }
    @PostMapping("/login")
    public Funcionario login(@RequestBody Map<String, String> credenciais) {
        String email = credenciais.get("email");
        String senha = credenciais.get("senha");
        return service.login(email, senha);
    }

    // POST /auth/funcionarios — cria um novo funcionário (só admin usa)
    @PostMapping("/funcionarios")
    public Funcionario criar(@RequestBody Funcionario funcionario) {
        return service.salvar(funcionario);
    }
}