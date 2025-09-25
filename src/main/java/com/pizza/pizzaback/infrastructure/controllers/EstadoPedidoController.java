package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.infrastructure.persistence.entity.EstadoPedidoEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.EstadoPedidoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estados-pedido")
public class EstadoPedidoController {
    private final EstadoPedidoRepository repo;
    public EstadoPedidoController(EstadoPedidoRepository repo) { this.repo = repo; }

    @GetMapping
    public List<EstadoPedidoEntity> all() { return repo.findAll(); }

    @PostMapping
    public EstadoPedidoEntity create(@RequestBody EstadoPedidoEntity e) { return repo.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<EstadoPedidoEntity> update(@PathVariable Long id, @RequestBody EstadoPedidoEntity e) {
        return repo.findById(id).map(found -> {
            if (e.getNombre() != null) found.setNombre(e.getNombre());
            return ResponseEntity.ok(repo.save(found));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
