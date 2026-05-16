package com.florir.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "Produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProduto;

    @Column(nullable = false, length = 100)
    private String nome;

    // BigDecimal é o tipo correto para valores monetários em Java
    // evita erros de arredondamento que float causaria
    @Column(nullable = false)
    private BigDecimal valorUnitario;

    @Column(nullable = false)
    private Integer estoque;

    // estoqueMinimo é usado para gerar alertas no dashboard
    @Column(nullable = false)
    private Integer estoqueMinimo;

    // ativo = true significa que o produto está disponível
    // ativo = false significa desativado (soft delete — não apaga do banco)
    @Column(nullable = false)
    private Boolean ativo;

    // @ManyToOne define a foreign key — muitos produtos pertencem a uma categoria
    // @JoinColumn define o nome da coluna FK no banco
    @ManyToOne
    @JoinColumn(name = "idCategoria", nullable = false)
    private Categoria categoria;

    // Getters e Setters
    public Integer getIdProduto() { return idProduto; }
    public void setIdProduto(Integer idProduto) { this.idProduto = idProduto; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public BigDecimal getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(BigDecimal valorUnitario) { this.valorUnitario = valorUnitario; }

    public Integer getEstoque() { return estoque; }
    public void setEstoque(Integer estoque) { this.estoque = estoque; }

    public Integer getEstoqueMinimo() { return estoqueMinimo; }
    public void setEstoqueMinimo(Integer estoqueMinimo) { this.estoqueMinimo = estoqueMinimo; }

    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}