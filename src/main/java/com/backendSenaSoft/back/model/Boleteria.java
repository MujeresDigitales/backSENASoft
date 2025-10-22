package com.backendSenaSoft.back.model;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "boleteria")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Boleteria {

    @Id
    private String id;

    @Field("evento_id")
    private String eventoId;

    @Field("localidad_id")
    private String localidadId;

    @Field("valor")
    private Double valor;

    @Field("cantidad_total_boletas")
    private Integer cantidadTotalBoletas;

    @Field("cantidad_disponible")
    private Integer cantidadDisponible;

    @Field("fecha_compra")
    private LocalDateTime fechaCompra;
}
