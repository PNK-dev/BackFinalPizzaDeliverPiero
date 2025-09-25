package com.pizza.pizzaback.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PRODUCTO_TAMANIO")
public class ProductoTamanioEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PRODUCTO_TAMANIO")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_PRODUCTO")
    private ProductoEntity producto;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_TAMANIO")
    private TamanioPizzaEntity tamanio;

    @Column(name = "PRECIO", nullable = false)
    private Double precio;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ProductoEntity getProducto() { return producto; }
    public void setProducto(ProductoEntity producto) { this.producto = producto; }
    public TamanioPizzaEntity getTamanio() { return tamanio; }
    public void setTamanio(TamanioPizzaEntity tamanio) { this.tamanio = tamanio; }
    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }
}
