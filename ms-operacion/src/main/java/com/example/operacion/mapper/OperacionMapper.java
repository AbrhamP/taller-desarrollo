package com.example.operacion.mapper;

import com.example.operacion.model.Operacion;
import com.example.operacion.dto.OperacionDTO;

public class OperacionMapper {
    public static OperacionDTO toDto(Operacion o){
        if(o==null) return null;
        return new OperacionDTO(o.getIdOperacion(), o.getIdCliente(), o.getTipoOperacion(), o.getTotal());
    }
    public static Operacion fromDto(OperacionDTO dto){
        if(dto==null) return null;
        return new Operacion(dto.getIdOperacion(), dto.getIdCliente(), dto.getTipoOperacion(), dto.getTotal());
    }
}
