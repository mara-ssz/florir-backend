package com.florir.service;

import com.florir.model.EntradaEstoque;
import com.florir.repository.EntradaEstoqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

@Service
public class EntradaEstoqueService {

    @Autowired
    private EntradaEstoqueRepository repository;

    @Autowired
    private ProdutoService produtoService;

    // @Transactional garante que o registro da entrada e a atualização
    // do estoque acontecem juntos — se um falhar, o outro é revertido
    @Transactional
    public EntradaEstoque registrarEntrada(EntradaEstoque entrada) {
        entrada.setDataHora(LocalDateTime.now());

        // Salva o registro da entrada no histórico
        EntradaEstoque salva = repository.save(entrada);

        // Atualiza o estoque do produto
        produtoService.adicionarEstoque(
            entrada.getProduto().getIdProduto(),
            entrada.getQuantidade()
        );

        return salva;
    }
}