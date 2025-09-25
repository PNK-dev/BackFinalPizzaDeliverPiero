package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.infrastructure.persistence.entity.IngredienteEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.IngredienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
public class IngredienteController {
    private final IngredienteRepository repo;
    public IngredienteController(IngredienteRepository repo) { this.repo = repo; }

    @GetMapping
    public List<IngredienteEntity> all() { return repo.findAll(); }

    @PostMapping
    public IngredienteEntity create(@RequestBody IngredienteEntity e) { return repo.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<IngredienteEntity> update(@PathVariable Long id, @RequestBody IngredienteEntity e) {
        return repo.findById(id).map(found -> {
            if (e.getNombre() != null) found.setNombre(e.getNombre());
            if (e.getPrecioExtra() != null) found.setPrecioExtra(e.getPrecioExtra());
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
