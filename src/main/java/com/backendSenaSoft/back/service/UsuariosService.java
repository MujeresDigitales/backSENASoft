package com.backendSenaSoft.back.service;

import com.backendSenaSoft.back.model.Usuarios;
import com.backendSenaSoft.back.repository.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuariosService {
    @Autowired
    private UsuariosRepository usuariosRepository;

    public Usuarios login(String email, String contrasena) {
        Usuarios user = usuariosRepository.findByEmail(email);
        if (user != null && user.getContrasena().equals(contrasena)) {
            return user;
        }
        return null;
    }

    public Usuarios registrar(Usuarios usuario) {
        usuario.setRol("COMPRADOR");
        return usuariosRepository.save(usuario);
    }
}