package com.florir.model;

import jakarta.persistence.*;

@Entity
@Table(name = "Funcionarios")
public class Funcionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idFuncionario;

    @Column(nullable = false, length = 50)
    private String nome;

    // unique = true garante que não existam dois funcionários com o mesmo email
    @Column(nullable = false, length = 100, unique = true)
    private String email;

    // A senha é guardada como hash — nunca em texto puro
    @Column(nullable = false, length = 100)
    private String senha;

    // cargo só aceita os valores definidos no CHECK do banco
    @Column(nullable = false, length = 20)
    private String cargo;

    @Column(nullable = false)
    private Boolean ativo;

    // Getters e Setters
    public Integer getIdFuncionario() { return idFuncionario; }
    public void setIdFuncionario(Integer idFuncionario) { this.idFuncionario = idFuncionario; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }

    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
}