package com.example.bakery.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int cantidad;
    private float subtotal;

    @ManyToOne
    @JoinColumn(name ="pedido_id")
    private Pedido pedido;

    @ManyToOne
    @JoinColumn(name ="producto_id")
    private Producto producto;

}
