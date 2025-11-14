package com.example.producto.service;

import org.springframework.stereotype.Service;
import com.example.producto.repository.ProductoRepository;
import com.example.producto.model.Producto;
import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {
    private final ProductoRepository repo;
    public ProductoService(ProductoRepository repo){ this.repo = repo; }

    public Producto save(Producto p){ return repo.save(p); }
    public Optional<Producto> findById(Long id){ return repo.findById(id); }
    public List<Producto> listAll(){ return repo.findAll(); }
}
