package com.backendSenaSoft.back.filter;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

import com.backendSenaSoft.back.model.Eventos;

public class FiltroDepartamento {

    private final String departamento;

    public FiltroDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public List<Eventos> filtrar(List<Eventos> eventos) {
        if (eventos == null) {
            return Collections.emptyList();
        }
        if (departamento == null || departamento.trim().isEmpty()) {
            return eventos;
        }

        return eventos.stream()
                .filter(e -> e.getDepartamento() != null && e.getDepartamento().equalsIgnoreCase(departamento))
                .collect(Collectors.toList());
    }
}
