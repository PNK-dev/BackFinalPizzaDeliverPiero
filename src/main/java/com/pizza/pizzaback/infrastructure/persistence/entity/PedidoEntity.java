package com.pizza.pizzaback.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "PEDIDO")
public class PedidoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_PEDIDO")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_CLIENTE")
    private ClienteEntity cliente;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_METODO_PAGO")
    private MetodoPagoEntity metodoPago;

    @ManyToOne(optional = false)
    @JoinColumn(name = "ID_ESTADO_PEDIDO")
    private EstadoPedidoEntity estadoPedido;

    @Column(name = "FECHA_PEDIDO")
    private LocalDateTime fechaPedido;

    @Column(name = "TOTAL")
    private Double total;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PedidoDetalleEntity> detalles = new ArrayList<>();

    public void addDetalle(PedidoDetalleEntity det) {
        det.setPedido(this);
        this.detalles.add(det);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ClienteEntity getCliente() { return cliente; }
    public void setCliente(ClienteEntity cliente) { this.cliente = cliente; }
    public MetodoPagoEntity getMetodoPago() { return metodoPago; }
    public void setMetodoPago(MetodoPagoEntity metodoPago) { this.metodoPago = metodoPago; }
    public EstadoPedidoEntity getEstadoPedido() { return estadoPedido; }
    public void setEstadoPedido(EstadoPedidoEntity estadoPedido) { this.estadoPedido = estadoPedido; }
    public LocalDateTime getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDateTime fechaPedido) { this.fechaPedido = fechaPedido; }
    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }
    public List<PedidoDetalleEntity> getDetalles() { return detalles; }
    public void setDetalles(List<PedidoDetalleEntity> detalles) { this.detalles = detalles; }
}
