package com.backendSenaSoft.back.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.backendSenaSoft.back.model.Boleteria;

@Repository
public interface BoletoRepository extends MongoRepository<Boleteria, String> {
    java.util.List<Boleteria> findByEventoId(String eventoId);
}
