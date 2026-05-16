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

    // Adiciona um item ao pedido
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

    // Chama a procedure do banco que já faz tudo:
    // atualiza status, forma de pagamento e subtrai o estoque
    // @Transactional garante que se algo falhar tudo é revertido
    @Transactional
    public Pedido finalizarPedido(Integer idPedido, String formaPagamento) {
        // Executa a procedure sp_finalizar_pedido no banco
        pedidoRepository.finalizarPedido(idPedido, formaPagamento);

        // Retorna o pedido atualizado para o React
        return pedidoRepository.findById(idPedido)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    }

    // Cancela o pedido
    public Pedido cancelarPedido(Integer idPedido) {
        Pedido pedido = pedidoRepository.findById(idPedido)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        pedido.setStatus("cancelado");
        return pedidoRepository.save(pedido);
    }
}