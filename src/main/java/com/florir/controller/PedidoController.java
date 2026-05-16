package com.florir.controller;

import com.florir.model.Pedido;
import com.florir.model.ItemPedido;
import com.florir.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService service;

    // POST /pedidos — cria um novo pedido
    @PostMapping
    public Pedido criar(@RequestBody Pedido pedido) {
        return service.criarPedido(pedido);
    }

    // POST /pedidos/1/itens — adiciona um item ao pedido de id 1
    @PostMapping("/{id}/itens")
    public ItemPedido adicionarItem(
        @PathVariable Integer id,
        @RequestBody ItemPedido item
    ) {
        item.getPedido().setIdPedido(id);
        return service.adicionarItem(item);
    }

    // PUT /pedidos/1/finalizar — finaliza o pedido de id 1
    // Recebe a forma de pagamento no corpo da requisição
    @PutMapping("/{id}/finalizar")
    public Pedido finalizar(
        @PathVariable Integer id,
        @RequestBody Map<String, String> body
    ) {
        return service.finalizarPedido(id, body.get("formaPagamento"));
    }

    // PUT /pedidos/1/cancelar — cancela o pedido de id 1
    @PutMapping("/{id}/cancelar")
    public Pedido cancelar(@PathVariable Integer id) {
        return service.cancelarPedido(id);
    }
}