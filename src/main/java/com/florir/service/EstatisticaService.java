package com.florir.service;

import com.florir.model.Pedido;
import com.florir.repository.PedidoRepository;
import com.florir.repository.ItemPedidoRepository;
import com.florir.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@Service
public class EstatisticaService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    @Autowired
    private ProdutoService produtoService;

    // Injetado para chamar a function e a view do banco
    @Autowired
    private ProdutoRepository produtoRepository;

    // Retorna o total de vendas de hoje
    public Double vendasHoje() {
        Double total = pedidoRepository.somarVendasHoje();
        return total != null ? total : 0.0;
    }

    // Retorna a quantidade de produtos abaixo do estoque mínimo
    public Integer quantidadeProdutosEmFalta() {
        return produtoService.listarEstoqueBaixo().size();
    }

    // Retorna a última venda finalizada
    public Pedido ultimaVenda() {
        return pedidoRepository.findTopByStatusOrderByDataHoraDesc("finalizado");
    }

    // Retorna os 5 produtos mais vendidos — usado no gráfico de barras
    public List<Object[]> topProdutosMaisVendidos() {
        return itemPedidoRepository.findTopProdutosMaisVendidos();
    }

    // Retorna vendas dos últimos 7 dias para o gráfico de linha
    public List<Pedido> vendasUltimos7Dias() {
        LocalDateTime inicio = LocalDate.now().minusDays(7).atStartOfDay();
        LocalDateTime fim = LocalDateTime.now();
        return pedidoRepository.findByDataHoraBetween(inicio, fim);
    }

    // Monta o resumo completo do dashboard em um único objeto
    public Map<String, Object> resumoDashboard() {
        Map<String, Object> resumo = new HashMap<>();
        resumo.put("vendasHoje", vendasHoje());
        resumo.put("produtosEmFalta", quantidadeProdutosEmFalta());
        resumo.put("ultimaVenda", ultimaVenda());
        resumo.put("topProdutos", topProdutosMaisVendidos());
        resumo.put("vendasSemana", vendasUltimos7Dias());
        return resumo;
    }

    // Usa a function do banco para buscar estoque baixo com detalhes
    // Retorna também a quantidade faltante de cada produto
    public List<Object[]> estoqueBaixoDetalhado() {
        return produtoRepository.buscarEstoqueBaixoDetalhado();
    }

    // Usa a view do banco para buscar histórico completo de vendas
    // Junta Pedidos + Funcionarios + Produtos + Categorias em uma consulta só
    public List<Object[]> resumoVendas() {
        return produtoRepository.buscarResumoVendas();
    }
}