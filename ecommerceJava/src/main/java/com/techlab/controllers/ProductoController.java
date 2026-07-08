package com.techlab.controller;
import com.techlab.model.Producto;
import com.techlab.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    @Autowired private ProductoService service;
    @GetMapping public List<Producto> get() { return service.listar(); }
    @PostMapping public Producto post(@RequestBody Producto p) { return service.guardar(p); }
}