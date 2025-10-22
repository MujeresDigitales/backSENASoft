package com.backendSenaSoft.back.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backendSenaSoft.back.model.Eventos;
import com.backendSenaSoft.back.service.EventosService;

@RestController
@RequestMapping("/eventos")
public class EventosController {

    private final EventosService service;

    public EventosController(EventosService service) {
        this.service = service;
    }

    @PostMapping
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
}
