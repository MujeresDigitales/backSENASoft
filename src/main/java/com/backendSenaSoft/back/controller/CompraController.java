package com.backendSenaSoft.back.controller;

import com.backendSenaSoft.back.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/compra")
public class CompraController {
    @Autowired
    private AuthService authService;

    public static class CompraRequest {
        public String userId;
        public String documento;
        public String eventoId;
        public String localidadId;
        public int cantidad;
        public double valorTotal;
    }

    @PostMapping("/realizar")
    public ResponseEntity<?> realizarCompra(@RequestBody CompraRequest request) {
        if (!authService.isAuthenticated(request.userId)) {
            return ResponseEntity.status(401).body("Usuario no autenticado");
        }
        if (!authService.hasRole(request.userId, "COMPRADOR")) {
            return ResponseEntity.status(403).body("No tiene permisos para comprar");
        }
        // Aquí deberías agregar la lógica para guardar la compra en la base de datos
        // usando los datos recibidos en el request
        // Ejemplo:
        // compraService.realizarCompra(request);
        return ResponseEntity.ok("Compra realizada");
    }
}
