package com.pizza.pizzaback.infrastructure.persistence.repository;

import com.pizza.pizzaback.infrastructure.persistence.entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AdminRepository extends JpaRepository<AdminEntity, Long> {
    Optional<AdminEntity> findByUsuario(String usuario);
    boolean existsByUsuarioIgnoreCase(String usuario);
}
