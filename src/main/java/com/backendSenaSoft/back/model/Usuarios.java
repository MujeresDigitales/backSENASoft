package com.backendSenaSoft.back.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuarios {

    @Id
    private String id;

    @Field("nombres_usuario")
    private String nombreUsuario;

    @Field("apellidos_usuario")
    private String apellidosUsuario;

    @Field("tipo_documento")
    private String tipoDocumento;

    @Field("numero_documento")
    private String numeroDocumento;

    @Field("email")
    private String email;

    @Field("contrasena")
    private String contrasena;

    @Field("confirmar_contrasena")
    private String confirmarContrasena;

    @Field("telefono")
    private String telefono;

    @Field("rol")
    private String rol;
}
