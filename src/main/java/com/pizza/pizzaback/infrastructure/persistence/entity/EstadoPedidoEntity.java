package com.pizza.pizzaback.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "ESTADO_PEDIDO")
public class EstadoPedidoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_ESTADO")
    private Long id;

    @Column(name = "NOMBRE", nullable = false)
    private String nombre;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
