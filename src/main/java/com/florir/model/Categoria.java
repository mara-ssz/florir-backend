package com.florir.model;

import jakarta.persistence.*;

// @Entity indica que esta classe representa uma tabela no banco de dados
@Entity
// @Table define o nome exato da tabela no banco
@Table(name = "Categorias")
public class Categoria {

    // @Id define que este campo é a chave primária
    // @GeneratedValue com IDENTITY significa autoincremento (igual ao identity do SQL)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCategoria;

    // @Column define as regras do campo — nullable = false significa NOT NULL
    @Column(nullable = false, length = 100)
    private String nome;

    @Column(length = 200)
    private String descricao; // campo opcional, pode ser null

    // Getters e Setters
    // São necessários para o Spring conseguir ler e escrever os dados do objeto
    public Integer getIdCategoria() { return idCategoria; }
    public void setIdCategoria(Integer idCategoria) { this.idCategoria = idCategoria; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
