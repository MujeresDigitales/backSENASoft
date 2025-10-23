package com.backendSenaSoft.back.controller;

import com.backendSenaSoft.back.model.Usuarios;
import com.backendSenaSoft.back.service.UsuariosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosController {
    @Autowired
    private UsuariosService usuariosService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuarios loginRequest) {
        Usuarios user = usuariosService.login(loginRequest.getEmail(), loginRequest.getContrasena());
        if (user == null) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
        return ResponseEntity.ok(user);
    }

    @PostMapping("/registrar")
    public ResponseEntity<?> registrar(@RequestBody Usuarios usuario) {
        Usuarios nuevoUsuario = usuariosService.registrar(usuario);
        return ResponseEntity.ok(nuevoUsuario);
    }
}