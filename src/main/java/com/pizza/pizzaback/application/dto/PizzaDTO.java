package com.pizza.pizzaback.application.dto;

import com.pizza.pizzaback.domain.models.Pizza;

public class PizzaDTO {
    public String nombre;
    public Double precio;
    public String descripcion;
    public String imagenUrl;

    public Pizza toDomain() {
        return new Pizza(null, nombre, descripcion, precio, imagenUrl);
    }

}
