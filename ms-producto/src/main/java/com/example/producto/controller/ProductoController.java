package com.example.producto.controller;

import org.springframework.web.bind.annotation.*;
import com.example.producto.service.ProductoService;
import com.example.producto.model.Producto;
import com.example.producto.dto.ProductoDTO;
import com.example.producto.mapper.ProductoMapper;
import com.example.producto.config.ApiRoutes;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.BASE)
public class ProductoController {
    private final ProductoService service;
    public ProductoController(ProductoService service){ this.service = service; }

    @PostMapping("/crear")
    public ResponseEntity<?> create(@RequestBody ProductoDTO dto){
        Producto p = ProductoMapper.fromDto(dto);
        Producto saved = service.save(p);
        return ResponseEntity.ok(ProductoMapper.toDto(saved));
    }

    @PutMapping("/actualizarPrecio")
    public ResponseEntity<?> actualizarPrecio(@RequestParam Long id, @RequestParam Double nuevoPrecio){
        var opt = service.findById(id);
        if(opt.isEmpty()) return ResponseEntity.notFound().build();
        Producto p = opt.get();
        p.setPrecio(nuevoPrecio);
        Producto saved = service.save(p);
        return ResponseEntity.ok(ProductoMapper.toDto(saved));
    }

    @GetMapping("/list")
    public ResponseEntity<List<ProductoDTO>> list(){
        return ResponseEntity.ok(service.listAll().stream().map(ProductoMapper::toDto).toList());
    }
}
