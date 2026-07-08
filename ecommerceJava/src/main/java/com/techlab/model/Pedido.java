package com.techlab.model;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Entity
@Data
public class Pedido {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String estado; // Pendiente, Confirmado, etc.
    @OneToMany(cascade = CascadeType.ALL)
    private List<LineaPedido> lineas;
}