package com.backendSenaSoft.back.dto;

public class ArtistaConEventoDTO {
    private String id;
    private String codigo;
    private String nombreArtista;
    private String generoMusical;
    private String ciudadOrigen;
    private String eventoId;
    private String nombreEvento;

    public ArtistaConEventoDTO() {}

    public ArtistaConEventoDTO(String id, String codigo, String nombreArtista, String generoMusical, String ciudadOrigen, String eventoId, String nombreEvento) {
        this.id = id;
        this.codigo = codigo;
        this.nombreArtista = nombreArtista;
        this.generoMusical = generoMusical;
        this.ciudadOrigen = ciudadOrigen;
        this.eventoId = eventoId;
        this.nombreEvento = nombreEvento;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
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
    public String getNombreEvento() { return nombreEvento; }
    public void setNombreEvento(String nombreEvento) { this.nombreEvento = nombreEvento; }
}
