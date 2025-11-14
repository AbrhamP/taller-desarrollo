package com.example.operacion.controller;

import org.springframework.web.bind.annotation.*;
import com.example.operacion.service.OperacionService;
import com.example.operacion.model.Operacion;
import com.example.operacion.dto.OperacionDTO;
import com.example.operacion.mapper.OperacionMapper;
import com.example.operacion.config.ApiRoutes;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping(ApiRoutes.BASE)
public class OperacionController {
    private final OperacionService service;
    public OperacionController(OperacionService service){ this.service = service; }

    @PostMapping("/registrar")
    public ResponseEntity<?> registrar(@RequestBody OperacionDTO dto){
        Operacion o = OperacionMapper.fromDto(dto);
        Operacion saved = service.save(o);
        return ResponseEntity.ok(OperacionMapper.toDto(saved));
    }

    @GetMapping("/list")
    public ResponseEntity<List<OperacionDTO>> list(){
        return ResponseEntity.ok(service.listAll().stream().map(OperacionMapper::toDto).toList());
    }
}
