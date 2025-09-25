package com.pizza.pizzaback.infrastructure.persistence.repository;

import com.pizza.pizzaback.infrastructure.persistence.entity.TamanioPizzaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TamanioPizzaRepository extends JpaRepository<TamanioPizzaEntity, Long> {}
