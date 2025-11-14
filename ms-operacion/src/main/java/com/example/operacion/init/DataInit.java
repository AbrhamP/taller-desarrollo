package com.example.operacion.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.operacion.service.OperacionService;
import com.example.operacion.model.Operacion;

@Component
public class DataInit implements CommandLineRunner {
    private final OperacionService service;
    public DataInit(OperacionService service){ this.service = service; }

    @Override
    public void run(String... args) throws Exception {
        if(service.listAll().isEmpty()){
            service.save(new Operacion(null, 100L, "COMPRA", 50.0));
            service.save(new Operacion(null, 101L, "VENTA", 20.0));
            service.save(new Operacion(null, 102L, "COMPRA", 10.5));
        }
    }
}
