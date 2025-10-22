package com.backendSenaSoft.back.controller;

import com.backendSenaSoft.back.model.Localidades;
import com.backendSenaSoft.back.service.LocalidadesService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/localidades")
public class LocalidadesController {

    private final LocalidadesService service;

    public LocalidadesController(LocalidadesService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> createLocalidad(@RequestBody Localidades localidad) {
        try {
            Localidades nuevaLocalidad = service.createLocalidad(localidad);
            return new ResponseEntity<>(nuevaLocalidad, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (IllegalStateException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }
}
