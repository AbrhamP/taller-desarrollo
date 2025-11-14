package com.example.producto.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.producto.service.ProductoService;
import com.example.producto.model.Producto;

@Component
public class DataInit implements CommandLineRunner {
    private final ProductoService service;
    public DataInit(ProductoService service){ this.service = service; }

    @Override
    public void run(String... args) throws Exception {
        if(service.listAll().isEmpty()){
            service.save(new Producto(null, "Manzana", 0.5));
            service.save(new Producto(null, "Pan", 1.2));
            service.save(new Producto(null, "Leche", 0.9));
        }
    }
}
