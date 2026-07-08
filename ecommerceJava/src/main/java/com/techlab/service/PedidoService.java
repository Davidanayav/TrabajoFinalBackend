package com.techlab.service;

import com.techlab.model.*;
import com.techlab.repository.*;
import com.techlab.exceptions.StockInsuficienteException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private ProductoRepository prodRepo;

    @Autowired
    private PedidoRepository pedRepo;

    /**
     * Procesa un pedido validando el stock de cada producto.
     * Utiliza @Transactional para asegurar que si algo falla, 
     * los cambios en el stock no se guarden (integridad de datos).
     */
    @Transactional
    public Pedido crearPedido(Pedido pedido) {
        
        // 1. Validar stock antes de realizar cualquier cambio
        for (LineaPedido lp : pedido.getLineas()) {
            Producto p = prodRepo.findById(lp.getProductoId())
                    .orElseThrow(() -> new RuntimeException("Producto con ID " + lp.getProductoId() + " no encontrado."));

            if (p.getStock() < lp.getCantidad()) {
                // Lanzamos la excepción personalizada que definimos
                throw new StockInsuficienteException("Stock insuficiente para el producto: " + p.getNombre() + 
                                                     ". Stock actual: " + p.getStock());
            }
        }

        // 2. Si llegamos aquí, hay stock suficiente. Procedemos a descontar.
        for (LineaPedido lp : pedido.getLineas()) {
            Producto p = prodRepo.findById(lp.getProductoId()).get();
            p.setStock(p.getStock() - lp.getCantidad());
            prodRepo.save(p);
        }

        // 3. Guardar el pedido
        pedido.setEstado("PENDIENTE");
        return pedRepo.save(pedido);
    }
}