package com.pizza.pizzaback.application.usecases;

import com.pizza.pizzaback.application.dto.PedidoDTO;
import com.pizza.pizzaback.infrastructure.persistence.entity.*;
import com.pizza.pizzaback.infrastructure.persistence.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
public class CrearPedidoUseCase {
    private final PedidoRepository pedidoRepo;
    private final ClienteRepository clienteRepo;
    private final MetodoPagoRepository metodoPagoRepo;
    private final EstadoPedidoRepository estadoPedidoRepo;
    private final ProductoRepository productoRepo;
    private final TamanioPizzaRepository tamanioRepo;
    private final TipoMasaRepository tipoMasaRepo;
    private final IngredienteRepository ingredienteRepo;
    private final ProductoTamanioRepository productoTamanioRepo;

    public CrearPedidoUseCase(PedidoRepository pedidoRepo, ClienteRepository clienteRepo, MetodoPagoRepository metodoPagoRepo,
                              EstadoPedidoRepository estadoPedidoRepo, ProductoRepository productoRepo,
                              TamanioPizzaRepository tamanioRepo, TipoMasaRepository tipoMasaRepo,
                              IngredienteRepository ingredienteRepo, ProductoTamanioRepository productoTamanioRepo) {
        this.pedidoRepo = pedidoRepo;
        this.clienteRepo = clienteRepo;
        this.metodoPagoRepo = metodoPagoRepo;
        this.estadoPedidoRepo = estadoPedidoRepo;
        this.productoRepo = productoRepo;
        this.tamanioRepo = tamanioRepo;
        this.tipoMasaRepo = tipoMasaRepo;
        this.ingredienteRepo = ingredienteRepo;
        this.productoTamanioRepo = productoTamanioRepo;
    }

    public PedidoEntity execute(PedidoDTO dto) {
        PedidoEntity pedido = new PedidoEntity();
        pedido.setCliente(clienteRepo.findById(dto.idCliente).orElseThrow());
        pedido.setMetodoPago(metodoPagoRepo.findById(dto.idMetodoPago).orElseThrow());
        pedido.setEstadoPedido(estadoPedidoRepo.findById(dto.idEstadoPedido).orElseThrow());
        pedido.setFechaPedido(LocalDateTime.now());
        pedido.setTotal(0.0);

        double total = 0.0;
        if (dto.detalles != null) {
            for (PedidoDTO.DetalleDTO d : dto.detalles) {
                PedidoDetalleEntity det = new PedidoDetalleEntity();
                det.setProducto(productoRepo.findById(d.idProducto).orElseThrow());
                det.setTamanio(tamanioRepo.findById(d.idTamanio).orElseThrow());
                det.setTipoMasa(tipoMasaRepo.findById(d.idTipoMasa).orElseThrow());
                det.setCantidad(d.cantidad);
                // precio unitario: DTO > PRODUCTO_TAMANIO > PRODUCTO
                double precioBase;
                if (d.precioUnitario != null) {
                    precioBase = d.precioUnitario;
                } else {
                    precioBase = productoTamanioRepo
                            .findByProducto_IdAndTamanio_Id(d.idProducto, d.idTamanio)
                            .map(ProductoTamanioEntity::getPrecio)
                            .orElseGet(() -> Objects.requireNonNullElse(det.getProducto().getPrecio(), 0.0));
                }

                double extraTamanio = det.getTamanio().getPrecioExtra() != null ? det.getTamanio().getPrecioExtra() : 0.0;
                double extraMasa = det.getTipoMasa().getPrecioExtra() != null ? det.getTipoMasa().getPrecioExtra() : 0.0;

                double extraIngredientesUnit = 0.0;
                if (d.ingredientes != null) {
                    for (PedidoDTO.IngredienteDTO ingDTO : d.ingredientes) {
                        IngredienteEntity ing = ingredienteRepo.findById(ingDTO.idIngrediente).orElseThrow();
                        double precioIng = ing.getPrecioExtra() != null ? ing.getPrecioExtra() : 0.0;
                        extraIngredientesUnit += precioIng * ingDTO.cantidad; // por unidad
                    }
                }

                double precioUnit = precioBase + extraTamanio + extraMasa + extraIngredientesUnit;
                det.setPrecioUnitario(precioUnit);
                double subtotal = precioUnit * d.cantidad;
                det.setSubtotal(subtotal);

                if (d.ingredientes != null) {
                    for (PedidoDTO.IngredienteDTO ingDTO : d.ingredientes) {
                        PedidoIngredienteEntity pi = new PedidoIngredienteEntity();
                        pi.setIngrediente(ingredienteRepo.findById(ingDTO.idIngrediente).orElseThrow());
                        pi.setCantidad(ingDTO.cantidad);
                        det.addIngrediente(pi);
                    }
                }

                pedido.addDetalle(det);
                total += subtotal;
            }
        }

        pedido.setTotal(total);
        return pedidoRepo.save(pedido);
    }
}
