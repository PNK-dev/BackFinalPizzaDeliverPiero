package com.pizza.pizzaback.infrastructure.persistence.repository;

import com.pizza.pizzaback.infrastructure.persistence.entity.ProductoTamanioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ProductoTamanioRepository extends JpaRepository<ProductoTamanioEntity, Long> {
    Optional<ProductoTamanioEntity> findByProducto_IdAndTamanio_Id(Long productoId, Long tamanioId);
}
