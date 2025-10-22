package com.backendSenaSoft.back.service;

import com.backendSenaSoft.back.model.Localidades;
import com.backendSenaSoft.back.repository.LocalidadesRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LocalidadesService {

    private final LocalidadesRepository repository;

    public LocalidadesService(LocalidadesRepository repository) {
        this.repository = repository;
    }

    public Localidades createLocalidad(Localidades localidad) {
        if (localidad.getCodigoLocalidad() == null || localidad.getCodigoLocalidad().isEmpty()) {
            throw new IllegalArgumentException("El código de localidad es obligatorio.");
        }
        if (repository.existsByCodigoLocalidad(localidad.getCodigoLocalidad())) {
            throw new IllegalStateException("Ya existe una localidad con el código proporcionado.");
        }
        return repository.save(localidad);
    }

    public List<Localidades> obtenerTodasLasLocalidades() {
        return repository.findAll();
    }
}
