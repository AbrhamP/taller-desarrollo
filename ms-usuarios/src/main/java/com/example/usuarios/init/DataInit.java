package com.example.usuarios.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.example.usuarios.service.UsuarioService;
import com.example.usuarios.model.Usuario;

@Component
public class DataInit implements CommandLineRunner {
    private final UsuarioService service;
    public DataInit(UsuarioService service){ this.service = service; }

    @Override
    public void run(String... args) throws Exception {
        // insert 3 sample users if none exist
        if(service.listAll().isEmpty()){
            service.create(new Usuario("u1", "alice", "pass1"));
            service.create(new Usuario("u2", "bob", "pass2"));
            service.create(new Usuario("u3", "carol", "pass3"));
        }
    }
}
