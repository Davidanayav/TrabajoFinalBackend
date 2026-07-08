package com.techlab.model;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class LineaPedido {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer productoId;
    private Integer cantidad;
}