package com.example.cineplus;

public class PeliculaApi {

    private String record;
    private String pelicula;
    private String dia;
    private String hora;
    private String usuario;

    public PeliculaApi() {
    }

    public PeliculaApi(String pelicula, String dia, String hora, String usuario) {
        this.pelicula = pelicula;
        this.dia = dia;
        this.hora = hora;
        this.usuario = usuario;
    }

    public String getRecord() {
        return record;
    }

    public void setRecord(String record) {
        this.record = record;
    }

    public String getPelicula() {
        return pelicula;
    }

    public void setPelicula(String pelicula) {
        this.pelicula = pelicula;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
