package com.example.usuarios.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.usuarios.model.Usuario;
import java.util.Optional;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {
    Optional<Usuario> findByNombre(String nombre);
}
