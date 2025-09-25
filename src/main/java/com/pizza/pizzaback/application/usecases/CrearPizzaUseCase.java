package com.pizza.pizzaback.application.usecases;

import com.pizza.pizzaback.domain.models.Pizza;
import com.pizza.pizzaback.domain.repositories.PizzaRepository;
import org.springframework.stereotype.Service;

@Service
public class CrearPizzaUseCase {

    private final PizzaRepository pizzaRepository;

    public CrearPizzaUseCase(PizzaRepository pizzaRepository) {
        this.pizzaRepository = pizzaRepository;
    }

    public Pizza execute(Pizza pizza) {
        if (pizza.getNombre() == null || pizza.getNombre().isBlank()) {
            throw new IllegalArgumentException("El nombre de la pizza es obligatorio");
        }
        if (pizza.getPrecio() == null || pizza.getPrecio() <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que cero");
        }

        return pizzaRepository.save(pizza);
    }
}
