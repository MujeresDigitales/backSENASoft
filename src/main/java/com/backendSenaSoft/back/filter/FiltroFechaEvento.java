package com.backendSenaSoft.back.filter;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.backendSenaSoft.back.model.Eventos;

public class FiltroFechaEvento {

    private final LocalDate fechaInicio;

    public FiltroFechaEvento(LocalDate fechaInicio){
        this.fechaInicio = fechaInicio;
    }
    
    public List<Eventos> filtrar(List<Eventos> eventos) {
        if (eventos == null) {
            return Collections.emptyList();
        }
            if (fechaInicio == null) {
                return eventos;
            }
            return eventos.stream()
                .filter(e -> fechaInicio.equals(e.getFechaInicio()))
                .collect(Collectors.toList());
    }
}
