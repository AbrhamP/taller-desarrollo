package com.example.operacion.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.operacion.model.Operacion;

public interface OperacionRepository extends JpaRepository<Operacion, Long> {
}
