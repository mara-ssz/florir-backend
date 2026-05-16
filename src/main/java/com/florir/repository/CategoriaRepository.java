package com.florir.repository;

import com.florir.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// JpaRepository já vem com os métodos básicos prontos:
// save(), findAll(), findById(), deleteById()
// O primeiro parâmetro é a entidade, o segundo é o tipo da chave primária
@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
    // Não precisamos escrever nada aqui para o CRUD básico funcionar
}