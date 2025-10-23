package com.backendSenaSoft.back.repository;

import com.backendSenaSoft.back.model.Localidades;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LocalidadesRepository extends MongoRepository<Localidades, String> {
    boolean existsByCodigoLocalidad(String codigoLocalidad);

    // Método para filtrar localidades por eventoId
    java.util.List<Localidades> findByEventoId(String eventoId);
}
