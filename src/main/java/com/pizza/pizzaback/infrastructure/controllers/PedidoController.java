package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.application.dto.PedidoDTO;
import com.pizza.pizzaback.application.usecases.CrearPedidoUseCase;
import com.pizza.pizzaback.infrastructure.persistence.entity.PedidoEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.PedidoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final CrearPedidoUseCase crearPedidoUseCase;
    private final PedidoRepository pedidoRepo;

    public PedidoController(CrearPedidoUseCase crearPedidoUseCase, PedidoRepository pedidoRepo) {
        this.crearPedidoUseCase = crearPedidoUseCase;
        this.pedidoRepo = pedidoRepo;
    }

    @PostMapping
    public ResponseEntity<PedidoEntity> create(@RequestBody @Valid PedidoDTO dto) {
        return ResponseEntity.ok(crearPedidoUseCase.execute(dto));
    }

    @GetMapping
    public List<PedidoEntity> all() { return pedidoRepo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<PedidoEntity> byId(@PathVariable Long id) {
        return pedidoRepo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
