package com.florir.repository;

import com.florir.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Integer> {

    // Busca pedidos entre duas datas — usado nos gráficos de estatística
    List<Pedido> findByDataHoraBetween(LocalDateTime inicio, LocalDateTime fim);

    // Query personalizada — soma o total de vendas de hoje
    // @Query permite escrever o SQL direto quando o nome do método não é suficiente
    @Query("SELECT SUM(p.valorTotal) FROM Pedido p WHERE CAST(p.dataHora AS date) = CURRENT_DATE")
    Double somarVendasHoje();

    // Busca o último pedido finalizado
    Pedido findTopByStatusOrderByDataHoraDesc(String status);
}
