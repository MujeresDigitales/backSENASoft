package com.backendSenaSoft.back.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.index.Indexed;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "localidades")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Localidades {

    @Id
    private String id;

    @Field("codigo_localidad")
    @Indexed(unique = true)
    private String codigoLocalidad;

    @Field("nombre_localidad")
    private String nombreLocalidad;


    @Field("evento_id")
    private String eventoId;

    @Field("descripcion")
    private String descripcion;

    public Localidades(String codigoLocalidad, String nombreLocalidad, String descripcion, String eventoId) {
        this.codigoLocalidad = codigoLocalidad;
        this.nombreLocalidad = nombreLocalidad;
        this.descripcion = descripcion;
        this.eventoId = eventoId;
    }
}
