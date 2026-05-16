package com.florir.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.io.Serializable;


@Entity
@Table(name = "ItensPedido")
public class ItemPedido {

    // @EmbeddedId usa a classe auxiliar como chave primária composta
    @EmbeddedId
    private ItemPedidoId id; // Note: This line will remain as it is, but the class ItemPedidoId will be removed.

    // @MapsId conecta o campo da chave composta com a FK do Pedido
    @ManyToOne
    @MapsId("idPedido")
    @JoinColumn(name = "idPedido")
    private Pedido pedido;

    // @MapsId conecta o campo da chave composta com a FK do Produto
    @ManyToOne
    @MapsId("idProduto")
    @JoinColumn(name = "idProduto")
    private Produto produto;

    @Column(nullable = false)
    private Integer quantidade;

    // Guardamos o preço no momento da venda — mesmo que o produto mude de preço depois
    @Column(nullable = false)
    private BigDecimal valorUnitario;

    // subtotal = quantidade * valorUnitario, calculado antes do INSERT
    @Column(nullable = false)
    private BigDecimal subtotal;

    // Getters e Setters
    public ItemPedidoId getId() { return id; }
    public void setId(ItemPedidoId id) { this.id = id; }

    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    public BigDecimal getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(BigDecimal valorUnitario) { this.valorUnitario = valorUnitario; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}