package com.backendSenaSoft.back.dto;

public class LocalidadDTO {
    private Long id;
    private String nombre;
    private int boletasDisponibles;
    private Double valor;

    public LocalidadDTO() {}

    public LocalidadDTO(Long id, String nombre, int boletasDisponibles, Double valor) {
        this.id = id;
        this.nombre = nombre;
        this.boletasDisponibles = boletasDisponibles;
        this.valor = valor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public int getBoletasDisponibles() { return boletasDisponibles; }
    public void setBoletasDisponibles(int boletasDisponibles) { this.boletasDisponibles = boletasDisponibles; }
    public Double getValor() { return valor; }
    public void setValor(Double valor) { this.valor = valor; }
}
