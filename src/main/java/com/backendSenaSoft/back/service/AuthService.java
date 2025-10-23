package com.backendSenaSoft.back.service;

import com.backendSenaSoft.back.model.Usuarios;
import com.backendSenaSoft.back.repository.UsuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UsuariosRepository usuariosRepository;

    public Usuarios login(String email, String contrasena) {
        Usuarios user = usuariosRepository.findByEmail(email);
        if (user != null && user.getContrasena().equals(contrasena)) {
            return user;
        }
        return null;
    }

    public boolean isAuthenticated(String userId) {
        return usuariosRepository.findById(userId).isPresent();
    }

    public boolean hasRole(String userId, String roleName) {
        Usuarios user = usuariosRepository.findById(userId).orElse(null);
        return user != null && user.getRol().equals(roleName);
    }
}
