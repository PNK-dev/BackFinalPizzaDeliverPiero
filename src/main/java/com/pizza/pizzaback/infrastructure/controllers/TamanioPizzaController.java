package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.infrastructure.persistence.entity.TamanioPizzaEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.TamanioPizzaRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tamanios")
public class TamanioPizzaController {
    private final TamanioPizzaRepository repo;
    public TamanioPizzaController(TamanioPizzaRepository repo) { this.repo = repo; }

    @GetMapping
    public List<TamanioPizzaEntity> all() { return repo.findAll(); }

    @PostMapping
    public TamanioPizzaEntity create(@RequestBody TamanioPizzaEntity e) { return repo.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<TamanioPizzaEntity> update(@PathVariable Long id, @RequestBody TamanioPizzaEntity e) {
        return repo.findById(id).map(found -> {
            if (e.getNombre() != null) found.setNombre(e.getNombre());
            if (e.getDescripcion() != null) found.setDescripcion(e.getDescripcion());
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
