package com.backendSenaSoft.back.service;

import com.backendSenaSoft.back.model.Artistas;
import com.backendSenaSoft.back.repository.ArtistasRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ArtistasService {
    public List<Artistas> obtenerArtistasPorCodigo(String codigo) {
        return artistasRepository.findByCodigo(codigo);
    }

    private final ArtistasRepository artistasRepository;

    public ArtistasService(ArtistasRepository artistasRepository) {
        this.artistasRepository = artistasRepository;
    }

    public Artistas registrarArtista(Artistas artista) {
        return artistasRepository.save(artista);
    }

    public List<Artistas> obtenerTodosLosArtistas() {
        return artistasRepository.findAll();
    }

    public Optional<Artistas> obtenerArtistaPorId(String id) {
        return artistasRepository.findById(id);
    }
}