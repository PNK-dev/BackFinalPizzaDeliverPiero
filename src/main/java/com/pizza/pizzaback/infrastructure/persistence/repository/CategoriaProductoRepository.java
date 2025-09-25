package com.pizza.pizzaback.infrastructure.persistence.repository;

import com.pizza.pizzaback.infrastructure.persistence.entity.CategoriaProductoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaProductoRepository extends JpaRepository<CategoriaProductoEntity, Long> {}
