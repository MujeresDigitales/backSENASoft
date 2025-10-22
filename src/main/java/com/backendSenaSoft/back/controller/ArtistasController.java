package com.backendSenaSoft.back.controller;

import com.backendSenaSoft.back.model.Artistas;
import com.backendSenaSoft.back.service.ArtistasService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/artistas")
@CrossOrigin(origins = "*")
public class ArtistasController {

    private final ArtistasService artistasService;

    public ArtistasController(ArtistasService artistasService) {
        this.artistasService = artistasService;
    }


    @PostMapping("/registrar")
    public ResponseEntity<Artistas> registrarArtista(@RequestBody ArtistaRequest request) {
        // Crear objeto Artista desde el request
        Artistas artista = new Artistas();
        artista.setCodigo(request.getCodigo());
        artista.setNombreArtista(request.getNombreArtista());
        artista.setGeneroMusical(request.getGeneroMusical());
        artista.setCiudadOrigen(request.getCiudadOrigen());

      
        Artistas artistaRegistrado = artistasService.registrarArtista(artista);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(artistaRegistrado);
    }

    // Endpoint para obtener un artista específico por ID
    @GetMapping("/{id}")
    public ResponseEntity<Artistas> obtenerArtistaPorId(@PathVariable String id) {
        return artistasService.obtenerArtistaPorId(id)
                .map(artista -> ResponseEntity.ok(artista))
                .orElse(ResponseEntity.notFound().build());
    }

    // Clase interna para el request body del registro
    public static class ArtistaRequest {
        private String codigo;
        private String nombreArtista;
        private String generoMusical;
        private String ciudadOrigen;

        // Constructors
        public ArtistaRequest() {}

        public ArtistaRequest(String codigo, String nombreArtista, String generoMusical, String ciudadOrigen) {
            this.codigo = codigo;
            this.nombreArtista = nombreArtista;
            this.generoMusical = generoMusical;
            this.ciudadOrigen = ciudadOrigen;
        }

        // Getters and Setters
        public String getCodigo() {
            return codigo;
        }

        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }

        public String getNombreArtista() {
            return nombreArtista;
        }

        public void setNombreArtista(String nombreArtista) {
            this.nombreArtista = nombreArtista;
        }

        public String getGeneroMusical() {
            return generoMusical;
        }

        public void setGeneroMusical(String generoMusical) {
            this.generoMusical = generoMusical;
        }

        public String getCiudadOrigen() {
            return ciudadOrigen;
        }

        public void setCiudadOrigen(String ciudadOrigen) {
            this.ciudadOrigen = ciudadOrigen;
        }
    }
}