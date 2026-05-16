package com.florir.repository;

import com.florir.model.ItemPedido;
import com.florir.model.ItemPedidoId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, ItemPedidoId> {

    // Query que retorna os 5 produtos mais vendidos
    // GROUP BY agrupa por produto, ORDER BY ordena pela quantidade total vendida
    @Query("SELECT i.produto.nome, SUM(i.quantidade) as total FROM ItemPedido i GROUP BY i.produto.nome ORDER BY total DESC")
    List<Object[]> findTopProdutosMaisVendidos();
}