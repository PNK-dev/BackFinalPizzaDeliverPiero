package com.pizza.pizzaback.infrastructure.persistence.repository;

import com.pizza.pizzaback.infrastructure.persistence.entity.PizzaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringPizzaRepository extends JpaRepository<PizzaEntity, Long> {}
