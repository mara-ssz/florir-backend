package com.florir.service;

import com.florir.model.Produto;
import com.florir.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    // Lista apenas produtos ativos — os desativados não aparecem no PDV
    public List<Produto> listarAtivos() {
        return repository.findByAtivoTrue();
    }

    public List<Produto> listarTodos() {
        return repository.findAll();
    }

    // Retorna produtos com estoque abaixo do mínimo — usado no dashboard
    public List<Produto> listarEstoqueBaixo() {
        return repository.findByEstoqueLessThanEstoqueMinimo();
    }

    public Produto salvar(Produto produto) {
        return repository.save(produto);
    }

    // Soft delete — não apaga do banco, só desativa
    // Preserva o histórico de vendas
    public Produto desativar(Integer id) {
        Produto produto = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        produto.setAtivo(false);
        return repository.save(produto);
    }

    // Atualiza o estoque quando uma entrada é registrada
    public Produto adicionarEstoque(Integer id, Integer quantidade) {
        Produto produto = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        produto.setEstoque(produto.getEstoque() + quantidade);
        return repository.save(produto);
    }

    // Diminui o estoque quando uma venda é finalizada
    public Produto removerEstoque(Integer id, Integer quantidade) {
        Produto produto = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        produto.setEstoque(produto.getEstoque() - quantidade);
        return repository.save(produto);
    }
}