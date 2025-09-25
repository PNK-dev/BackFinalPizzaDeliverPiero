package com.pizza.pizzaback.infrastructure.controllers;

import com.pizza.pizzaback.infrastructure.persistence.entity.CategoriaProductoEntity;
import com.pizza.pizzaback.infrastructure.persistence.entity.ProductoEntity;
import com.pizza.pizzaback.infrastructure.persistence.repository.CategoriaProductoRepository;
import com.pizza.pizzaback.infrastructure.persistence.repository.ProductoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository productoRepo;
    private final CategoriaProductoRepository categoriaRepo;

    public ProductoController(ProductoRepository productoRepo, CategoriaProductoRepository categoriaRepo) {
        this.productoRepo = productoRepo;
        this.categoriaRepo = categoriaRepo;
    }

    @GetMapping
    public List<ProductoEntity> all() { return productoRepo.findAll(); }

    @PostMapping
    public ResponseEntity<ProductoEntity> create(@RequestBody ProductoEntity e) {
        if (e.getCategoria() == null || e.getCategoria().getId() == null) {
            return ResponseEntity.badRequest().build();
        }
        CategoriaProductoEntity cat = categoriaRepo.findById(e.getCategoria().getId()).orElse(null);
        if (cat == null) return ResponseEntity.badRequest().build();
        e.setCategoria(cat);
        return ResponseEntity.ok(productoRepo.save(e));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductoEntity> update(@PathVariable Long id, @RequestBody ProductoEntity e) {
        return productoRepo.findById(id)
                .map(found -> {
                    if (e.getCategoria() != null && e.getCategoria().getId() != null) {
                        categoriaRepo.findById(e.getCategoria().getId()).ifPresent(found::setCategoria);
                    }
                    if (e.getNombre() != null) found.setNombre(e.getNombre());
                    if (e.getDescripcion() != null) found.setDescripcion(e.getDescripcion());
                    if (e.getPrecio() != null) found.setPrecio(e.getPrecio());
                    return ResponseEntity.ok(productoRepo.save(found));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!productoRepo.existsById(id)) return ResponseEntity.notFound().build();
        productoRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
