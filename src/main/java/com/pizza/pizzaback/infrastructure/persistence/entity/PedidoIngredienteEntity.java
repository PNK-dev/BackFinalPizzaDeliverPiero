package com.pizza.pizzaback.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PEDIDO_INGREDIENTE")
public class PedidoIngredienteEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PEDIDO_INGREDIENTE")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_PEDIDO_DETALLE")
    private PedidoDetalleEntity pedidoDetalle;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_INGREDIENTE")
    private IngredienteEntity ingrediente;

    @Column(name = "CANTIDAD", nullable = false)
    private Integer cantidad;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public PedidoDetalleEntity getPedidoDetalle() { return pedidoDetalle; }
    public void setPedidoDetalle(PedidoDetalleEntity pedidoDetalle) { this.pedidoDetalle = pedidoDetalle; }
    public IngredienteEntity getIngrediente() { return ingrediente; }
    public void setIngrediente(IngredienteEntity ingrediente) { this.ingrediente = ingrediente; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}
