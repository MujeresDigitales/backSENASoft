package com.backendSenaSoft.back.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.access.prepost.PreAuthorize;

import com.backendSenaSoft.back.model.Eventos;
import com.backendSenaSoft.back.service.EventosService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/eventos")
public class EventosController {
    @GetMapping("/municipios")
    public ResponseEntity<List<String>> obtenerMunicipios() {
        List<String> municipios = service.obtenerMunicipiosUnicos();
        return ResponseEntity.ok(municipios);
    }

    @GetMapping("/departamentos")
    public ResponseEntity<List<String>> obtenerDepartamentos() {
        List<String> departamentos = service.obtenerDepartamentosUnicos();
        return ResponseEntity.ok(departamentos);
    }

    private final EventosService service;

    public EventosController(EventosService service) {
        this.service = service;
    }

    @PostMapping
        @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> crearEvento(@RequestBody Eventos evento) {
        try {
            Eventos saved = service.crearEvento(evento);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al crear el evento");
        }
    }

    @GetMapping
    public ResponseEntity<List<Eventos>> listarEventos() {
        List<Eventos> lista = service.obtenerTodosLosEventos();
        return ResponseEntity.ok(lista);
    }

    @GetMapping("/municipio/{municipio}")
    public ResponseEntity<List<Eventos>> eventosPorMunicipio(@PathVariable String municipio) {
        List<Eventos> resultados = service.obtenerEventosPorMunicipio(municipio);
        return ResponseEntity.ok(resultados);
    }

    @GetMapping("/departamento/{departamento}")
    public ResponseEntity<List<Eventos>> eventosPorDepartamento(@PathVariable String departamento) {
        List<Eventos> resultados = service.obtenerEventosPorDepartamento(departamento);
        return ResponseEntity.ok(resultados);
    }

    @GetMapping("/fecha/{fechaInicio}")
    public ResponseEntity<List<Eventos>> eventosPorFechaInicio(@PathVariable String fechaInicio) {
        List<Eventos> resultados = service.obtenerEventosPorFecha(fechaInicio);
        return ResponseEntity.ok(resultados);
    }
}
