package com.example.hexagonal.domain.service;

import com.example.hexagonal.domain.model.Producto;
import com.example.hexagonal.domain.port.in.*;
import com.example.hexagonal.domain.port.out.ProductoRepositoryPort;

import java.math.BigDecimal;
import java.util.List;

public class ProductoDomainService implements CrearProductoUseCase, ListarProductosUseCase {

    private final ProductoRepositoryPort repository;

    public ProductoDomainService(ProductoRepositoryPort repository) {
        this.repository = repository;
    }

    public Producto crear(Producto producto) {
        if (producto.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Precio inválido");
        }
        return repository.guardar(producto);
    }

    public List<Producto> listarTodos() {
        return repository.buscarTodos();
    }

    public Producto buscarPorId(Long id) {
        return repository.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }
}