package com.pizza.pizzaback.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PEDIDO_DETALLE")
public class PedidoDetalleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PEDIDO_DETALLE")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_PEDIDO")
    private PedidoEntity pedido;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_PRODUCTO")
    private ProductoEntity producto;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_TAMANIO")
    private TamanioPizzaEntity tamanio;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_TIPO_MASA")
    private TipoMasaEntity tipoMasa;

    @Column(name = "CANTIDAD", nullable = false)
    private Integer cantidad;

    @Column(name = "PRECIO_UNITARIO", nullable = false)
    private Double precioUnitario;

    @Column(name = "SUBTOTAL", nullable = false)
    private Double subtotal;

    @OneToMany(mappedBy = "pedidoDetalle", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PedidoIngredienteEntity> ingredientes = new ArrayList<>();

    public void addIngrediente(PedidoIngredienteEntity ing) {
        ing.setPedidoDetalle(this);
        this.ingredientes.add(ing);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public PedidoEntity getPedido() { return pedido; }
    public void setPedido(PedidoEntity pedido) { this.pedido = pedido; }
    public ProductoEntity getProducto() { return producto; }
    public void setProducto(ProductoEntity producto) { this.producto = producto; }
    public TamanioPizzaEntity getTamanio() { return tamanio; }
    public void setTamanio(TamanioPizzaEntity tamanio) { this.tamanio = tamanio; }
    public TipoMasaEntity getTipoMasa() { return tipoMasa; }
    public void setTipoMasa(TipoMasaEntity tipoMasa) { this.tipoMasa = tipoMasa; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public Double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(Double precioUnitario) { this.precioUnitario = precioUnitario; }
    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }
    public List<PedidoIngredienteEntity> getIngredientes() { return ingredientes; }
    public void setIngredientes(List<PedidoIngredienteEntity> ingredientes) { this.ingredientes = ingredientes; }
}
