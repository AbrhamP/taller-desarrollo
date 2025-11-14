package com.example.usuarios.mapper;

import com.example.usuarios.model.Usuario;
import com.example.usuarios.dto.UsuarioDTO;

public class UsuarioMapper {
    public static UsuarioDTO toDto(Usuario u){
        if(u==null) return null;
        return new UsuarioDTO(u.getIdUsuario(), u.getNombre());
    }
    public static Usuario fromDto(UsuarioDTO dto, String clave){
        if(dto==null) return null;
        Usuario u = new Usuario(dto.getIdUsuario(), dto.getNombre(), clave);
        return u;
    }
}
