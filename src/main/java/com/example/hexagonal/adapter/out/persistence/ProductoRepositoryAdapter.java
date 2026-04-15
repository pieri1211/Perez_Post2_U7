package com.example.hexagonal.adapter.out.persistence;

import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.out.ProductoRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class ProductoRepositoryAdapter implements ProductoRepositoryPort {

    private final ProductoJpaRepository repo;

    public ProductoRepositoryAdapter(ProductoJpaRepository repo) {
        this.repo = repo;
    }

    public Producto guardar(Producto p) {
        ProductoJpaEntity e = repo.save(new ProductoJpaEntity(null, p.getNombre(), p.getDescripcion(), p.getPrecio(), p.getStock()));
        return new Producto(e.getId(), e.getNombre(), e.getDescripcion(), e.getPrecio(), e.getStock());
    }

    public Optional<Producto> buscarPorId(Long id) {
        return repo.findById(id)
                .map(e -> new Producto(e.getId(), e.getNombre(), e.getDescripcion(), e.getPrecio(), e.getStock()));
    }

    public List<Producto> buscarTodos() {
        return repo.findAll().stream()
                .map(e -> new Producto(e.getId(), e.getNombre(), e.getDescripcion(), e.getPrecio(), e.getStock()))
                .collect(Collectors.toList());
    }

    public void eliminar(Long id) {
        repo.deleteById(id);
    }
}