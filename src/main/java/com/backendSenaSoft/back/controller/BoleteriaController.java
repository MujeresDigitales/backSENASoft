package com.backendSenaSoft.back.controller;

import com.backendSenaSoft.back.model.Boleteria;
import com.backendSenaSoft.back.model.Eventos;
import org.springframework.security.access.prepost.PreAuthorize;
import com.backendSenaSoft.back.model.Localidades;
import com.backendSenaSoft.back.service.BoleteriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boleteria")
@CrossOrigin(origins = "*")
public class BoleteriaController {

    private final BoleteriaService boleteriaService;

    public BoleteriaController(BoleteriaService boleteriaService) {
        this.boleteriaService = boleteriaService;
    }

        // Endpoint para consultar eventos disponibles por filtros
        @GetMapping("/consulta-eventos")
        public ResponseEntity<?> consultarEventosDisponibles(
                @RequestParam(required = false) String fecha,
                @RequestParam(required = false) String municipio,
                @RequestParam(required = false) String departamento) {
            try {
                var eventos = boleteriaService.consultarEventosDisponibles(fecha, municipio, departamento);
                return ResponseEntity.ok(eventos);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al consultar eventos");
            }
        }

    // Endpoint para obtener todos los eventos disponibles (para la lista de
    // selección)
    @GetMapping("/eventos")
    public ResponseEntity<List<Eventos>> obtenerEventos() {
        try {
            List<Eventos> eventos = boleteriaService.obtenerTodosLosEventos();
            return ResponseEntity.ok(eventos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Endpoint para obtener todas las localidades disponibles (para la lista de
    // selección)
    @GetMapping("/localidades")
    public ResponseEntity<List<Localidades>> obtenerLocalidades(@RequestParam(required = false) String eventoId) {
        try {
            List<Localidades> localidades;
            if (eventoId != null && !eventoId.isEmpty()) {
                localidades = boleteriaService.obtenerLocalidadesPorEvento(eventoId);
            } else {
                localidades = boleteriaService.obtenerTodasLasLocalidades();
            }
            return ResponseEntity.ok(localidades);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Endpoint para crear una nueva boletería
    @PostMapping("/crear")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> crearBoleteria(@RequestBody BoleteriaRequest request) {
        try {
            Boleteria boleteria = boleteriaService.crearBoleteria(
                    request.getEventoId(),
                    request.getLocalidadId(),
                    request.getValor(),
                    request.getCantidadTotal());
            return ResponseEntity.status(HttpStatus.CREATED).body(boleteria);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse(e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ErrorResponse("Error interno del servidor"));
        }
    }

    // Endpoint para obtener todas las boleterías
    @GetMapping
    public ResponseEntity<List<Boleteria>> obtenerTodasLasBoleterias() {
        try {
            List<Boleteria> boleterias = boleteriaService.obtenerTodasLasBoleterias();
            return ResponseEntity.ok(boleterias);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    public static class BoleteriaRequest {
        private String eventoId;
        private String localidadId;
        private Double valor;
        private Integer cantidadTotal;

        // Constructors
        public BoleteriaRequest() {
        }

        public BoleteriaRequest(String eventoId, String localidadId, Double valor, Integer cantidadTotal) {
            this.eventoId = eventoId;
            this.localidadId = localidadId;
            this.valor = valor;
            this.cantidadTotal = cantidadTotal;
        }

        // Getters and Setters
        public String getEventoId() {
            return eventoId;
        }

        public void setEventoId(String eventoId) {
            this.eventoId = eventoId;
        }

        public String getLocalidadId() {
            return localidadId;
        }

        public void setLocalidadId(String localidadId) {
            this.localidadId = localidadId;
        }

        public Double getValor() {
            return valor;
        }

        public void setValor(Double valor) {
            this.valor = valor;
        }

        public Integer getCantidadTotal() {
            return cantidadTotal;
        }

        public void setCantidadTotal(Integer cantidadTotal) {
            this.cantidadTotal = cantidadTotal;
        }
    }

    public static class ErrorResponse {
        private String mensaje;

        public ErrorResponse(String mensaje) {
            this.mensaje = mensaje;
        }

        public String getMensaje() {
            return mensaje;
        }

        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }
    }

    // Clase interna para respuestas de éxito
    public static class SuccessResponse {
        private String mensaje;

        public SuccessResponse(String mensaje) {
            this.mensaje = mensaje;
        }

        public String getMensaje() {
            return mensaje;
        }

        public void setMensaje(String mensaje) {
            this.mensaje = mensaje;
        }
    }
}