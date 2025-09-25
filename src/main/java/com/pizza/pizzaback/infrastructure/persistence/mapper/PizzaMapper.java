package com.pizza.pizzaback.infrastructure.persistence.mapper;

import com.pizza.pizzaback.domain.models.Pizza;
import com.pizza.pizzaback.infrastructure.persistence.entity.PizzaEntity;
import org.springframework.stereotype.Component;

@Component
public class PizzaMapper {

    // Convertir del dominio (Pizza) a la entidad JPA (PizzaEntity)
    public PizzaEntity toEntity(Pizza pizza) {
        if (pizza == null) {
            return null;
        }

        PizzaEntity entity = new PizzaEntity();
        entity.setId(pizza.getId());
        entity.setNombre(pizza.getNombre());
        entity.setDescripcion(pizza.getDescripcion());
        entity.setPrecio(pizza.getPrecio());
        entity.setImagenUrl(pizza.getImagenUrl());

        return entity;
    }

    // Convertir de la entidad JPA (PizzaEntity) al dominio (Pizza)
    public Pizza toDomain(PizzaEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Pizza(
                entity.getId(),
                entity.getNombre(),
                entity.getDescripcion(),
                entity.getPrecio(),
                entity.getImagenUrl()
        );
    }
}
