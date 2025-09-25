package com.pizza.pizzaback.infrastructure.persistence.repository;

import com.pizza.pizzaback.domain.models.Pizza;
import com.pizza.pizzaback.domain.repositories.PizzaRepository;
import com.pizza.pizzaback.infrastructure.persistence.entity.PizzaEntity;
import com.pizza.pizzaback.infrastructure.persistence.mapper.PizzaMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PizzaRepositoryImpl implements PizzaRepository {

    private final SpringPizzaRepository jpaRepository;
    private final PizzaMapper mapper;

    public PizzaRepositoryImpl(SpringPizzaRepository jpaRepository, PizzaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Pizza save(Pizza pizza) {
        PizzaEntity entity = mapper.toEntity(pizza);
        PizzaEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Pizza> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public List<Pizza> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
}
