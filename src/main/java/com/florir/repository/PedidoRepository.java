package com.florir.repository;

import com.florir.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    // Busca pedidos entre duas datas — usado nos gráficos de estatística
    List<Pedido> findByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);

    // Query personalizada — soma o total de vendas de hoje
    @Query("SELECT SUM(p.valorTotal) FROM Pedido p WHERE CAST(p.dataHora AS date) = CURRENT_DATE")
    Double somarVendasHoje();

    // Busca o último pedido finalizado
    Pedido findTopByStatusOrderByDataHoraDesc(String status);

    // Chama a procedure sp_finalizar_pedido que criamos no banco
    // O Spring executa: EXEC sp_finalizar_pedido @idPedido=?, @formaPagamento=?
    @Procedure(procedureName = "sp_finalizar_pedido")
    void finalizarPedido(
        @Param("idPedido") Integer idPedido,
        @Param("formaPagamento") String formaPagamento
    );
}