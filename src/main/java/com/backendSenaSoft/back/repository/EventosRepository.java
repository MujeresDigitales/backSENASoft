package com.backendSenaSoft.back.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.backendSenaSoft.back.model.Eventos;

@Repository
public interface EventosRepository extends MongoRepository<Eventos, String> {
    boolean existsByCodigo(Long codigo);
}
