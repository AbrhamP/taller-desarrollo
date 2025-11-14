package com.example.operacion.dto;

public class OperacionDTO {
    private Long idOperacion;
    private Long idCliente;
    private String tipoOperacion;
    private Double total;
    public OperacionDTO() {}
    public OperacionDTO(Long idOperacion, Long idCliente, String tipoOperacion, Double total){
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
