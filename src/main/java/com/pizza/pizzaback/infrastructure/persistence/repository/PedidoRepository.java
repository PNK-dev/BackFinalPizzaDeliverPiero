package com.pizza.pizzaback.infrastructure.persistence.repository;

import com.pizza.pizzaback.infrastructure.persistence.entity.PedidoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<PedidoEntity, Long> {}
