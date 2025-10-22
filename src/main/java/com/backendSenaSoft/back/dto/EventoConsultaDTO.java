package com.backendSenaSoft.back.dto;

import java.util.List;

public class EventoConsultaDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private String horario;
    private String fechaInicio;
    private String municipio;
    private List<ArtistaConEventoDTO> artistas;
    private List<LocalidadDTO> localidades;

    public EventoConsultaDTO() {}

    public EventoConsultaDTO(Long id, String nombre, String descripcion, String horario, String fechaInicio, String municipio, List<ArtistaConEventoDTO> artistas, List<LocalidadDTO> localidades) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.horario = horario;
        this.fechaInicio = fechaInicio;
        this.municipio = municipio;
        this.artistas = artistas;
        this.localidades = localidades;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
    public String getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(String fechaInicio) { this.fechaInicio = fechaInicio; }
    public String getMunicipio() { return municipio; }
    public void setMunicipio(String municipio) { this.municipio = municipio; }
    public List<ArtistaConEventoDTO> getArtistas() { return artistas; }
    public void setArtistas(List<ArtistaConEventoDTO> artistas) { this.artistas = artistas; }
    public List<LocalidadDTO> getLocalidades() { return localidades; }
    public void setLocalidades(List<LocalidadDTO> localidades) { this.localidades = localidades; }
}
