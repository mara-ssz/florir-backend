package com.florir.service;

import com.florir.model.Pedido;
import com.florir.model.ItemPedido;
import com.florir.model.ItemPedidoId;
import com.florir.repository.PedidoRepository;
import com.florir.repository.ItemPedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    @Autowired
    private ProdutoService produtoService;

    // Cria um novo pedido com status aberto
    public Pedido criarPedido(Pedido pedido) {
        pedido.setDataHora(LocalDateTime.now());
        pedido.setStatus("aberto");
        return pedidoRepository.save(pedido);
    }

    // Adiciona um item ao pedido e já subtrai do estoque
    public ItemPedido adicionarItem(ItemPedido item) {
        ItemPedidoId id = new ItemPedidoId();
        id.setIdPedido(item.getPedido().getIdPedido());
        id.setIdProduto(item.getProduto().getIdProduto());
        item.setId(id);

        // Calcula o subtotal automaticamente
        item.setSubtotal(
            item.getValorUnitario().multiply(
                new java.math.BigDecimal(item.getQuantidade())
            )
        );

        return itemPedidoRepository.save(item);
    }

    // @Transactional garante que se algo falhar, tudo é revertido
    // Finaliza o pedido, atualiza o estoque e registra a forma de pagamento
    @Transactional
    public Pedido finalizarPedido(Integer idPedido, String formaPagamento) {
        Pedido pedido = pedidoRepository.findById(idPedido)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        // Busca os itens do pedido e subtrai do estoque de cada produto
        List<ItemPedido> itens = itemPedidoRepository.findAll()
            .stream()
            .filter(i -> i.getPedido().getIdPedido().equals(idPedido))
            .toList();

        for (ItemPedido item : itens) {
            produtoService.removerEstoque(
                item.getProduto().getIdProduto(),
                item.getQuantidade()
            );
        }

        pedido.setStatus("finalizado");
        pedido.setFormaPagamento(formaPagamento);
        return pedidoRepository.save(pedido);
    }

    public Pedido cancelarPedido(Integer idPedido) {
        Pedido pedido = pedidoRepository.findById(idPedido)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setStatus("cancelado");
        return pedidoRepository.save(pedido);
    }
}