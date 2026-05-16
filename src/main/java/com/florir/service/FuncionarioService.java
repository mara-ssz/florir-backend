package com.florir.service;

import com.florir.model.Funcionario;
import com.florir.repository.FuncionarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FuncionarioService {

    @Autowired
    private FuncionarioRepository repository;

    // Lógica de login — verifica email e senha
    // Retorna o funcionário se as credenciais estiverem corretas
    public Funcionario login(String email, String senha) {
        Funcionario funcionario = repository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Email não encontrado"));

        // Compara a senha digitada com a senha guardada no banco
        // Futuramente substituir por BCrypt para maior segurança
        if (!funcionario.getSenha().equals(senha)) {
            throw new RuntimeException("Senha incorreta");
        }

        return funcionario;
    }

    public Funcionario salvar(Funcionario funcionario) {
        return repository.save(funcionario);
    }
}