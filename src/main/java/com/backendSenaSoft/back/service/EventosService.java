package com.backendSenaSoft.back.service;

import org.springframework.stereotype.Service;
import com.backendSenaSoft.back.model.Eventos;
import com.backendSenaSoft.back.repository.EventosRepository;
import com.backendSenaSoft.back.filter.FiltroDepartamento;
import com.backendSenaSoft.back.filter.FiltroMunicipio;
import java.util.List;

@Service
public class EventosService {
    public List<String> obtenerMunicipiosUnicos() {
        return repository.findAll().stream()
            .map(Eventos::getMunicipio)
            .filter(m -> m != null && !m.trim().isEmpty())
            .distinct()
            .toList();
    }

    public List<String> obtenerDepartamentosUnicos() {
        return repository.findAll().stream()
            .map(Eventos::getDepartamento)
            .filter(d -> d != null && !d.trim().isEmpty())
            .distinct()
            .toList();
    }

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

    public List<Eventos> obtenerEventosPorMunicipio(String municipio) {
        if (municipio == null || municipio.trim().isEmpty()) {
            return repository.findAll();
        }

        List<Eventos> resultados = repository.findByMunicipioIgnoreCase(municipio);
        if (resultados == null) {
            return new FiltroMunicipio(municipio).filtrar(repository.findAll());
        }
        return resultados;
    }

    public List<Eventos> obtenerEventosPorDepartamento(String departamento) {
        if (departamento == null || departamento.trim().isEmpty()) {
            return repository.findAll();
        }

        List<Eventos> resultados = repository.findByDepartamentoIgnoreCase(departamento);
        if (resultados == null || resultados.isEmpty()) {
            return new FiltroDepartamento(departamento).filtrar(repository.findAll());
        }
        return resultados;
    }

    public List<Eventos> obtenerEventosPorFecha(String fechaInicio) {
        if (fechaInicio == null || fechaInicio.trim().isEmpty()) {
            return repository.findAll();
        }

        List<Eventos> resultados = repository.findByFechaInicioIgnoreCase(fechaInicio);
        if (resultados == null) {
            return new FiltroMunicipio(fechaInicio).filtrar(repository.findAll());
        }
        return resultados;
    }
}
