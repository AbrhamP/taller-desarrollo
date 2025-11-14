package com.example.operacion.model;

import jakarta.persistence.*;

@Entity
@Table(name = "operacion")
public class Operacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idOperacion;
    private Long idCliente;
    private String tipoOperacion;
    private Double total;

    public Operacion() {}
    public Operacion(Long idOperacion, Long idCliente, String tipoOperacion, Double total){
        this.idOperacion = idOperacion; this.idCliente = idCliente; this.tipoOperacion = tipoOperacion; this.total = total;
    }
    public Long getIdOperacion(){ return idOperacion; }
    public void setIdOperacion(Long idOperacion){ this.idOperacion = idOperacion; }
    public Long getIdCliente(){ return idCliente; }
    public void setIdCliente(Long idCliente){ this.idCliente = idCliente; }
    public String getTipoOperacion(){ return tipoOperacion; }
    public void setTipoOperacion(String tipoOperacion){ this.tipoOperacion = tipoOperacion; }
    public Double getTotal(){ return total; }
    public void setTotal(Double total){ this.total = total; }
}
