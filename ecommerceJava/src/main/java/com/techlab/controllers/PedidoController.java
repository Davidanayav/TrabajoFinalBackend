package com.techlab.controller;
import com.techlab.model.Pedido;
import com.techlab.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    @Autowired private PedidoService service;
    @PostMapping public Pedido post(@RequestBody Pedido p) { return service.crearPedido(p); }
}