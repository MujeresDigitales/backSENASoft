package com.backendSenaSoft.back.filter;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.backendSenaSoft.back.model.Eventos;

public class FiltroMunicipio {

    private final String municipio;

    public FiltroMunicipio(String municipio) {
        this.municipio = municipio;
    }

    public List<Eventos> filtrar(List<Eventos> eventos) {
        if (eventos == null) {
            return Collections.emptyList();
        }
        if (municipio == null || municipio.trim().isEmpty()) {
            return eventos;
        }

        return eventos.stream()
                .filter(e -> e.getMunicipio() != null && e.getMunicipio().equalsIgnoreCase(municipio))
                .collect(Collectors.toList());
    }
}
