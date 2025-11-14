package com.example.usuarios.service;

import org.springframework.stereotype.Service;
import com.example.usuarios.repository.UsuarioRepository;
import com.example.usuarios.model.Usuario;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;
    public UsuarioService(UsuarioRepository repo){ this.repo = repo; }

    public Usuario create(Usuario u){ return repo.save(u); }
    public Optional<Usuario> findByNombre(String nombre){ return repo.findByNombre(nombre); }
    public List<Usuario> listAll(){ return repo.findAll(); }
}
