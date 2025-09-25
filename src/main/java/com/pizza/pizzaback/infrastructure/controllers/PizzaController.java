package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.application.dto.PizzaDTO;
import com.pizza.pizzaback.application.usecases.CrearPizzaUseCase;
import com.pizza.pizzaback.domain.models.Pizza;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.swing.*;

@RestController
@RequestMapping("/api/pizzas")
public class PizzaController {

    private final CrearPizzaUseCase crearPizzaUseCase;

    public PizzaController(CrearPizzaUseCase crearPizzaUseCase) {
        this.crearPizzaUseCase = crearPizzaUseCase;
    }

    @PostMapping
    public ResponseEntity<Pizza> crear(@RequestBody PizzaDTO dto) {
        Pizza pizza = dto.toDomain();
        Pizza nueva = crearPizzaUseCase.execute(pizza);
        return ResponseEntity.ok(nueva);
    }
}
