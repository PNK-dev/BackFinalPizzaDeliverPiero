package com.pizza.pizzaback.domain.repositories;

import com.pizza.pizzaback.domain.models.Pizza;

import java.util.List;
import java.util.Optional;

public interface PizzaRepository {
    Pizza save(Pizza pizza);
    Optional<Pizza> findById(Long id);
    List<Pizza> findAll();
    void deleteById(Long id);
}
