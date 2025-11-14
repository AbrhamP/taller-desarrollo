package com.example.operacion.service;

import org.springframework.stereotype.Service;
import com.example.operacion.repository.OperacionRepository;
import com.example.operacion.model.Operacion;
import java.util.List;
import java.util.Optional;

@Service
public class OperacionService {
    private final OperacionRepository repo;
    public OperacionService(OperacionRepository repo){ this.repo = repo; }

    public Operacion save(Operacion o){ return repo.save(o); }
    public Optional<Operacion> findById(Long id){ return repo.findById(id); }
    public List<Operacion> listAll(){ return repo.findAll(); }
}
