package com.backendSenaSoft.back.model;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "eventos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Eventos {

    @Id
    private String id;
    
    @Field("codigo")
    @Indexed(unique = true) 
    private Long codigo;

    @Field("nombre")
    @Indexed 
    private String nombre;

    @Field("descripcion")
    private String descripcion;

    @Field("fecha_inicio")
    private LocalDate fechaInicio;

    @Field("fecha_fin")
    private LocalDate fechaFin;

    @Field("hora_inicio")
    private LocalTime horaInicio;

    @Field("hora_fin")
    private LocalTime horaFin;

    @Field("lugar")
    private String lugar;

    @Field("municipio")
    private String municipio;

    @Field("departamento")
    private String departamento;

    public Eventos(Long codigo, String nombre, String descripcion, LocalDate fechaInicio, LocalDate fechaFin, LocalTime horaInicio, LocalTime horaFin, String lugar, String municipio, String departamento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.lugar = lugar;
        this.municipio = municipio;
        this.departamento = departamento;
    }
}
