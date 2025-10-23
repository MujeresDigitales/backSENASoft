package com.backendSenaSoft.back.service;

import com.backendSenaSoft.back.dto.ArtistaConEventoDTO;
import com.backendSenaSoft.back.dto.EventoConsultaDTO;
import com.backendSenaSoft.back.dto.LocalidadDTO;
import com.backendSenaSoft.back.model.Boleteria;
import com.backendSenaSoft.back.model.Eventos;
import com.backendSenaSoft.back.model.Localidades;
import com.backendSenaSoft.back.repository.BoletoRepository;
import com.backendSenaSoft.back.repository.EventosRepository;
import com.backendSenaSoft.back.repository.LocalidadesRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class BoleteriaService {

    private final BoletoRepository boletoRepository;
    private final EventosRepository eventosRepository;
    private final LocalidadesRepository localidadesRepository;
    private final com.backendSenaSoft.back.repository.ArtistasRepository artistasRepository;

    public BoleteriaService(BoletoRepository boletoRepository, 
                           EventosRepository eventosRepository,
                           LocalidadesRepository localidadesRepository,
                           com.backendSenaSoft.back.repository.ArtistasRepository artistasRepository) {
        this.boletoRepository = boletoRepository;
        this.eventosRepository = eventosRepository;
        this.localidadesRepository = localidadesRepository;
        this.artistasRepository = artistasRepository;
    }

    public List<Eventos> obtenerTodosLosEventos() {
        return eventosRepository.findAll();
    }

    public List<Localidades> obtenerTodasLasLocalidades() {
        return localidadesRepository.findAll();
    }

    public List<Localidades> obtenerLocalidadesPorEvento(String eventoId) {
        return localidadesRepository.findByEventoId(eventoId);
    }

    public Boleteria crearBoleteria(String eventoId, String localidadId, Double valor, Integer cantidadTotal) {
        // Validar que el evento existe
        Optional<Eventos> evento = eventosRepository.findById(eventoId);
        if (evento.isEmpty()) {
            throw new IllegalArgumentException("El evento con ID " + eventoId + " no existe");
        }

        // Validar que la localidad existe
        Optional<Localidades> localidad = localidadesRepository.findById(localidadId);
        if (localidad.isEmpty()) {
            throw new IllegalArgumentException("La localidad con ID " + localidadId + " no existe");
        }

        // Validar valores
        if (valor == null || valor <= 0) {
            throw new IllegalArgumentException("El valor debe ser mayor a 0");
        }

        if (cantidadTotal == null || cantidadTotal <= 0) {
            throw new IllegalArgumentException("La cantidad total debe ser mayor a 0");
        }

        Boleteria boleteria = new Boleteria();
        boleteria.setEventoId(eventoId);
        boleteria.setLocalidadId(localidadId);
        boleteria.setValor(valor);
        boleteria.setCantidadTotalBoletas(cantidadTotal);
        boleteria.setCantidadDisponible(cantidadTotal); // Inicialmente todas están disponibles
        boleteria.setFechaCompra(LocalDateTime.now());

        return boletoRepository.save(boleteria);
    }

    public List<Boleteria> obtenerTodasLasBoleterias() {
        return boletoRepository.findAll();
    }

    public Optional<Boleteria> obtenerBoleteriaPorId(String id) {
        return boletoRepository.findById(id);
    }

    public Boleteria actualizarBoleteria(String id, String eventoId, String localidadId, Double valor, Integer cantidadTotal) {
        Optional<Boleteria> boleteriaExistente = boletoRepository.findById(id);
        if (boleteriaExistente.isEmpty()) {
            throw new IllegalArgumentException("La boletería con ID " + id + " no existe");
        }

        // Validar que el evento existe
        if (!eventosRepository.existsById(eventoId)) {
            throw new IllegalArgumentException("El evento con ID " + eventoId + " no existe");
        }

        // Validar que la localidad existe
        if (!localidadesRepository.existsById(localidadId)) {
            throw new IllegalArgumentException("La localidad con ID " + localidadId + " no existe");
        }

        Boleteria boleteria = boleteriaExistente.get();
        boleteria.setEventoId(eventoId);
        boleteria.setLocalidadId(localidadId);
        boleteria.setValor(valor);
        boleteria.setCantidadTotalBoletas(cantidadTotal);
        // Mantener la cantidad disponible actual o ajustarla si es necesario
        if (cantidadTotal < boleteria.getCantidadDisponible()) {
            boleteria.setCantidadDisponible(cantidadTotal);
        }

        return boletoRepository.save(boleteria);
    }

    public void eliminarBoleteria(String id) {
        if (!boletoRepository.existsById(id)) {
            throw new IllegalArgumentException("La boletería con ID " + id + " no existe");
        }
        boletoRepository.deleteById(id);
    }

        public List<EventoConsultaDTO> consultarEventosDisponibles(String fecha, String municipio, String departamento) {
            List<Eventos> eventos = eventosRepository.findAll();
            // Filtrar por fecha
            if (fecha != null && !fecha.isEmpty()) {
                eventos = eventos.stream()
                    .filter(e -> e.getFechaInicio() != null && e.getFechaInicio().toString().equals(fecha))
                    .toList();
            }
            // Filtrar por municipio
            if (municipio != null && !municipio.isEmpty()) {
                eventos = eventos.stream()
                    .filter(e -> e.getMunicipio() != null && e.getMunicipio().equalsIgnoreCase(municipio))
                    .toList();
            }
            // Filtrar por departamento
            if (departamento != null && !departamento.isEmpty()) {
                eventos = eventos.stream()
                    .filter(e -> e.getDepartamento() != null && e.getDepartamento().equalsIgnoreCase(departamento))
                    .toList();
            }

            List<EventoConsultaDTO> resultado = new java.util.ArrayList<>();
            for (Eventos evento : eventos) {
                // Obtener artistas relacionados al evento
                List<ArtistaConEventoDTO> artistas = new java.util.ArrayList<>();
                var artistasEvento = artistasRepository.findByEventoId(evento.getId());
                for (var artista : artistasEvento) {
                    artistas.add(new ArtistaConEventoDTO(
                        artista.getId(),
                        artista.getCodigo(),
                        artista.getNombreArtista(),
                        artista.getGeneroMusical(),
                        artista.getCiudadOrigen(),
                        artista.getEventoId(),
                        evento.getNombre()
                    ));
                }

                // Obtener localidades y boletas disponibles
                List<Boleteria> boleterias = boletoRepository.findByEventoId(evento.getId());
                List<LocalidadDTO> localidades = new java.util.ArrayList<>();
                for (Boleteria boleteria : boleterias) {
                    Optional<Localidades> localidadOpt = localidadesRepository.findById(boleteria.getLocalidadId());
                    if (localidadOpt.isPresent()) {
                        Localidades localidad = localidadOpt.get();
                        Long idLocalidad = null;
                        try {
                            if (localidad.getId() != null) {
                                idLocalidad = Long.parseLong(localidad.getId());
                            }
                        } catch (Exception ex) {
                            idLocalidad = null;
                        }
                        localidades.add(new LocalidadDTO(
                            idLocalidad,
                            localidad.getNombreLocalidad(),
                            boleteria.getCantidadDisponible(),
                            boleteria.getValor()
                        ));
                    }
                }
                String horario = (evento.getHoraInicio() != null ? evento.getHoraInicio().toString() : "") + " - " + (evento.getHoraFin() != null ? evento.getHoraFin().toString() : "");
                String fechaInicio = evento.getFechaInicio() != null ? evento.getFechaInicio().toString() : "";
                resultado.add(new EventoConsultaDTO(
                    evento.getCodigo(),
                    evento.getNombre(),
                    evento.getDescripcion(),
                    horario,
                    fechaInicio,
                    evento.getMunicipio(),
                    artistas,
                    localidades
                ));
            }
            return resultado;
        }
}