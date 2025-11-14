package com.example.usuarios.controller;

import org.springframework.web.bind.annotation.*;
import com.example.usuarios.service.UsuarioService;
import com.example.usuarios.model.Usuario;
import com.example.usuarios.dto.UsuarioDTO;
import com.example.usuarios.mapper.UsuarioMapper;
import com.example.usuarios.config.ApiRoutes;
import java.util.Optional;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping(ApiRoutes.BASE)
public class AuthController {
    private final UsuarioService service;
    public AuthController(UsuarioService service){ this.service = service; }

    // Login endpoint: accepts nombre + clave, returns DTO if match
    public static class LoginRequest { public String nombre; public String clave; }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req){
        if(req==null || req.nombre==null) return ResponseEntity.badRequest().body("nombre required");
        Optional<Usuario> u = service.findByNombre(req.nombre);
        if(u.isPresent() && u.get().getClave().equals(req.clave)){
            return ResponseEntity.ok(UsuarioMapper.toDto(u.get()));
        }
        return ResponseEntity.status(401).body("invalid credentials");
    }

    // helper endpoints to insert sample users and list
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody UsuarioDTO dto){
        Usuario u = UsuarioMapper.fromDto(dto, "changeme");
        Usuario saved = service.create(u);
        return ResponseEntity.ok(UsuarioMapper.toDto(saved));
    }

    @GetMapping("/list")
    public ResponseEntity<?> list(){ return ResponseEntity.ok(service.listAll().stream().map(UsuarioMapper::toDto)); }
}
