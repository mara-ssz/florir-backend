package com.florir.repository;

import com.florir.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

    // Equivale a: SELECT * FROM Produtos WHERE ativo = true
    List<Produto> findByAtivoTrue();

    // Equivale a: SELECT * FROM Produtos WHERE estoque < estoqueMinimo
    List<Produto> findByEstoqueLessThanEstoqueMinimo();

    // Chama a function fn_produtos_estoque_baixo() do banco
    // Retorna produtos abaixo do estoque mínimo com quantidade faltante
    @Query(value = "SELECT * FROM fn_produtos_estoque_baixo()", nativeQuery = true)
    List<Object[]> buscarEstoqueBaixoDetalhado();

    // Chama a view vw_resumo_vendas
    // Retorna histórico completo de vendas com todos os detalhes
    @Query(value = "SELECT * FROM vw_resumo_vendas ORDER BY dataHora DESC", nativeQuery = true)
    List<Object[]> buscarResumoVendas();
}