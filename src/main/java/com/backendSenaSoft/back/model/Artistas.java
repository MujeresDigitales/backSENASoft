package com.backendSenaSoft.back.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "artistas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Artistas {

    @Id
    private String id;

    @Field("codigo")
    private String codigo;

    @Field("nombre_artista")
    private String nombreArtista;

    @Field("genero_musical")
    private String generoMusical;

    @Field("ciudad_origen")
    private String ciudadOrigen;

    @Field("evento_id")
    private String eventoId;
}
