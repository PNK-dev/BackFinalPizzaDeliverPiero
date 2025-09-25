package com.pizza.pizzaback.infrastructure.persistence.repository;

import com.pizza.pizzaback.infrastructure.persistence.entity.PedidoIngredienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoIngredienteRepository extends JpaRepository<PedidoIngredienteEntity, Long> {}
