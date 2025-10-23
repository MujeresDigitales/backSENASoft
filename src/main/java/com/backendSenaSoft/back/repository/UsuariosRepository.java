package com.backendSenaSoft.back.repository;


import com.backendSenaSoft.back.model.Usuarios;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuariosRepository extends MongoRepository<Usuarios, String> {
    boolean existsByEmail(String email);
    Usuarios findByEmail(String email);
}