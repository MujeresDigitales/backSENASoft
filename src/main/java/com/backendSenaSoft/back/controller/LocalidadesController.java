package com.backendSenaSoft.back.controller;

import com.backendSenaSoft.back.model.Localidades;
import com.backendSenaSoft.back.service.LocalidadesService;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/localidades")
@CrossOrigin(origins = "*")
public class LocalidadesController {

    private final LocalidadesService service;

    public LocalidadesController(LocalidadesService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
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

    @GetMapping
        @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Localidades>> obtenerTodasLasLocalidades() {
        try {
            List<Localidades> localidades = service.obtenerTodasLasLocalidades();
            return ResponseEntity.ok(localidades);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
