package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.infrastructure.persistence.entity.MetodoPagoEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.MetodoPagoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/metodos-pago")
public class MetodoPagoController {
    private final MetodoPagoRepository repo;
    public MetodoPagoController(MetodoPagoRepository repo) { this.repo = repo; }

    @GetMapping
    public List<MetodoPagoEntity> all() { return repo.findAll(); }

    @PostMapping
    public MetodoPagoEntity create(@RequestBody MetodoPagoEntity e) { return repo.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<MetodoPagoEntity> update(@PathVariable Long id, @RequestBody MetodoPagoEntity e) {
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
