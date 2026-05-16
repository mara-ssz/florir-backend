package com.florir.repository;

import com.florir.model.EntradaEstoque;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface EntradaEstoqueRepository extends JpaRepository<EntradaEstoque, Integer> {

    // Busca todas as entradas de um produto específico
    // Útil para ver o histórico de reposição de um produto
    List<EntradaEstoque> findByProdutoIdProduto(Integer idProduto);
}