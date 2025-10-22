package com.backendSenaSoft.back.service;

import org.springframework.stereotype.Service;
import com.backendSenaSoft.back.model.Eventos;
import com.backendSenaSoft.back.repository.EventosRepository;
import java.util.List;

@Service
public class EventosService {

    private final EventosRepository repository;

    public EventosService(EventosRepository repository) {
        this.repository = repository;
    }

    public Eventos crearEvento(Eventos evento) {
        if (evento == null) {
            throw new IllegalArgumentException("El evento no puede ser nulo");
        }

        if (evento.getCodigo() == null) {
            throw new IllegalArgumentException("El campo 'codigo' es obligatorio");
        }

        if (repository.existsByCodigo(evento.getCodigo())) {
            throw new IllegalStateException("Ya existe un evento con el codigo proporcionado");
        }

        return repository.save(evento);
    }

    public List<Eventos> obtenerTodosLosEventos() {
        return repository.findAll();
    }
}
