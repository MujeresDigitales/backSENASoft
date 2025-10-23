package com.backendSenaSoft.back.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.backendSenaSoft.back.model.Artistas;

@Repository
public interface ArtistasRepository extends MongoRepository<Artistas, String> {
    boolean existsByCodigo(String codigo);
    java.util.List<Artistas> findByEventoId(String eventoId);
    java.util.List<Artistas> findByCodigo(String codigo);
}