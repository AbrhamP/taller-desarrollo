package com.example.producto.mapper;

import com.example.producto.model.Producto;
import com.example.producto.dto.ProductoDTO;

public class ProductoMapper {
    public static ProductoDTO toDto(Producto p){
        if(p==null) return null;
        return new ProductoDTO(p.getIdProducto(), p.getNombre(), p.getPrecio());
    }
    public static Producto fromDto(ProductoDTO dto){
        if(dto==null) return null;
        return new Producto(dto.getIdProducto(), dto.getNombre(), dto.getPrecio());
    }
}
