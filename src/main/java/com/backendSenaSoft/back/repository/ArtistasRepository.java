package com.backendSenaSoft.back.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.backendSenaSoft.back.model.Artistas;

@Repository
public interface ArtistasRepository extends MongoRepository<Artistas, String> {
    
    // Método para verificar si existe un artista por código
    boolean existsByCodigo(String codigo);
}