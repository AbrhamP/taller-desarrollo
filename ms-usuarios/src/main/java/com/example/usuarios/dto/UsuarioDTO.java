package com.example.usuarios.dto;

public class UsuarioDTO {
    private String idUsuario;
    private String nombre;
    // omit clave for responses
    public UsuarioDTO() {}
    public UsuarioDTO(String idUsuario, String nombre) {
        this.idUsuario = idUsuario; this.nombre = nombre;
    }
    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
