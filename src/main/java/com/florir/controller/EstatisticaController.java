package com.florir.controller;

import com.florir.service.EstatisticaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/dashboard")
public class EstatisticaController {

    @Autowired
    private EstatisticaService service;

    // GET /dashboard/resumo — retorna todos os dados do dashboard de uma vez
    @GetMapping("/resumo")
    public Map<String, Object> resumo() {
        return service.resumoDashboard();
    }

    // GET /dashboard/estoque-baixo — quantidade de produtos abaixo do mínimo
    @GetMapping("/estoque-baixo")
    public Object estoqueBaixo() {
        return service.quantidadeProdutosEmFalta();
    }

    // GET /dashboard/mais-vendidos — top 5 produtos mais vendidos
    @GetMapping("/mais-vendidos")
    public Object maisVendidos() {
        return service.topProdutosMaisVendidos();
    }

    // GET /dashboard/vendas-semana — vendas dos últimos 7 dias para o gráfico
    @GetMapping("/vendas-semana")
    public Object vendasSemana() {
        return service.vendasUltimos7Dias();
    }

    // GET /dashboard/estoque-baixo-detalhado
    // Chama a function do banco e retorna produtos com quantidade faltante
    @GetMapping("/estoque-baixo-detalhado")
    public Object estoqueBaixoDetalhado() {
        return service.estoqueBaixoDetalhado();
    }

    // GET /dashboard/resumo-vendas
    // Chama a view do banco e retorna histórico completo de vendas
    @GetMapping("/resumo-vendas")
    public Object resumoVendas() {
        return service.resumoVendas();
    }
}