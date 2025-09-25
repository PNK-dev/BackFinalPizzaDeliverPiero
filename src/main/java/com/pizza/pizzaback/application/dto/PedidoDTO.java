package com.pizza.pizzaback.application.dto;

import java.util.List;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public class PedidoDTO {
    @NotNull
    public Long idCliente;
    @NotNull
    public Long idMetodoPago;
    @NotNull
    public Long idEstadoPedido;
    @NotEmpty
    public List<DetalleDTO> detalles;

    public static class DetalleDTO {
        @NotNull
        public Long idProducto;
        @NotNull
        public Long idTamanio;
        @NotNull
        public Long idTipoMasa;
        @NotNull
        @Min(1)
        public Integer cantidad;
        public Double precioUnitario; // opcional, si no viene se puede calcular desde PRODUCTO_TAMANIO
        public List<IngredienteDTO> ingredientes;
    }

    public static class IngredienteDTO {
        @NotNull
        public Long idIngrediente;
        @NotNull
        @Min(1)
        public Integer cantidad;
    }
}
