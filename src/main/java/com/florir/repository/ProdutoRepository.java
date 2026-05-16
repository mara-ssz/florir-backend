package com.florir.repository;

import com.florir.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

    // O Spring entende o nome do método e gera o SQL automaticamente
    // Equivale a: SELECT * FROM Produtos WHERE ativo = true
    List<Produto> findByAtivoTrue();

    // Equivale a: SELECT * FROM Produtos WHERE estoque < estoqueMinimo
    // Usado para o alerta de estoque baixo no dashboard
    List<Produto> findByEstoqueLessThanEstoqueMinimo();
}