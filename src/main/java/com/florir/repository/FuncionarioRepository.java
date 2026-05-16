package com.florir.repository;

import com.florir.model.Funcionario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface FuncionarioRepository extends JpaRepository<Funcionario, Integer> {

    // Usado no login — busca funcionário pelo email
    // Optional significa que pode não encontrar ninguém com esse email
    Optional<Funcionario> findByEmail(String email);
}