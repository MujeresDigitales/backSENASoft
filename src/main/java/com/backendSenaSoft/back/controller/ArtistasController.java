package com.backendSenaSoft.back.controller;

import com.backendSenaSoft.back.model.Artistas;
import com.backendSenaSoft.back.service.ArtistasService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/artistas")
@CrossOrigin(origins = "*")
public class ArtistasController {

    @Autowired
    private com.backendSenaSoft.back.repository.EventosRepository eventosRepository;

    @GetMapping("/con-evento")
    public ResponseEntity<?> listarArtistasConEvento() {
        var artistas = artistasService.obtenerTodosLosArtistas();
        var lista = new java.util.ArrayList<com.backendSenaSoft.back.dto.ArtistaConEventoDTO>();
        for (var artista : artistas) {
            String nombreEvento = null;
            if (artista.getEventoId() != null) {
                var eventoOpt = eventosRepository.findById(artista.getEventoId());
                if (eventoOpt.isPresent()) {
                    nombreEvento = eventoOpt.get().getNombre();
                }
            }
            lista.add(new com.backendSenaSoft.back.dto.ArtistaConEventoDTO(
                artista.getId(),
                artista.getCodigo(),
                artista.getNombreArtista(),
                artista.getGeneroMusical(),
                artista.getCiudadOrigen(),
                artista.getEventoId(),
                nombreEvento
            ));
        }
        return ResponseEntity.ok(lista);
    }

    private final ArtistasService artistasService;

    public ArtistasController(ArtistasService artistasService) {
        this.artistasService = artistasService;
    }


    @PostMapping("/registrar")
        @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Artistas> registrarArtista(@RequestBody ArtistaRequest request) {
        // Crear objeto Artista desde el request
        Artistas artista = new Artistas();
        artista.setCodigo(request.getCodigo());
        artista.setNombreArtista(request.getNombreArtista());
        artista.setGeneroMusical(request.getGeneroMusical());
        artista.setCiudadOrigen(request.getCiudadOrigen());

        // Validar conflicto de horario si se asigna evento
        if (request.getEventoId() != null) {
            var eventoNuevoOpt = eventosRepository.findById(request.getEventoId());
            if (eventoNuevoOpt.isPresent()) {
                // Buscar si el artista ya tiene evento asignado
                // (en este registro, normalmente no debería tener, pero por si acaso)
                if (artista.getEventoId() != null) {
                    var eventoActualOpt = eventosRepository.findById(artista.getEventoId());
                    if (eventoActualOpt.isPresent()) {
                        var eventoActual = eventoActualOpt.get();
                        var eventoNuevo = eventoNuevoOpt.get();
                        // Validar solapamiento de fechas y horas
                        boolean mismoDia = eventoActual.getFechaInicio().equals(eventoNuevo.getFechaInicio());
                        boolean solapaHora = eventoActual.getHoraInicio().isBefore(eventoNuevo.getHoraFin()) && eventoNuevo.getHoraInicio().isBefore(eventoActual.getHoraFin());
                        if (mismoDia && solapaHora) {
                            return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
                        }
                    }
                }
                artista.setEventoId(request.getEventoId());
            }
        }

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
    private String eventoId;

        public ArtistaRequest() {}

        public ArtistaRequest(String codigo, String nombreArtista, String generoMusical, String ciudadOrigen, String eventoId) {
            this.codigo = codigo;
            this.nombreArtista = nombreArtista;
            this.generoMusical = generoMusical;
            this.ciudadOrigen = ciudadOrigen;
            this.eventoId = eventoId;
        }

        // Getters and Setters
        public String getCodigo() { return codigo; }
        public void setCodigo(String codigo) { this.codigo = codigo; }
        public String getNombreArtista() { return nombreArtista; }
        public void setNombreArtista(String nombreArtista) { this.nombreArtista = nombreArtista; }
        public String getGeneroMusical() { return generoMusical; }
        public void setGeneroMusical(String generoMusical) { this.generoMusical = generoMusical; }
        public String getCiudadOrigen() { return ciudadOrigen; }
        public void setCiudadOrigen(String ciudadOrigen) { this.ciudadOrigen = ciudadOrigen; }
        public String getEventoId() { return eventoId; }
        public void setEventoId(String eventoId) { this.eventoId = eventoId; }
    }
}