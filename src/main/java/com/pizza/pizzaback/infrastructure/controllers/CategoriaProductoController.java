package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.infrastructure.persistence.entity.CategoriaProductoEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.CategoriaProductoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaProductoController {

    private final CategoriaProductoRepository repo;

    public CategoriaProductoController(CategoriaProductoRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<CategoriaProductoEntity> all() { return repo.findAll(); }

    @PostMapping
    public CategoriaProductoEntity create(@RequestBody CategoriaProductoEntity e) { return repo.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<CategoriaProductoEntity> update(@PathVariable Long id, @RequestBody CategoriaProductoEntity e) {
        return repo.findById(id)
                .map(found -> {
                    found.setNombre(e.getNombre());
                    return ResponseEntity.ok(repo.save(found));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
