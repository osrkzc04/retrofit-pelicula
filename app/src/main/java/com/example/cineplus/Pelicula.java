package com.example.cineplus;

public class Pelicula {
    private String titulo;
    private String hora;
    private  String dia;
    private String sinopsis;

    private int imagen;


    public Pelicula(String titulo, String hora, String dia, String sinopsis, int imagen) {
        this.titulo = titulo;
        this.hora = hora;
        this.sinopsis = sinopsis;
        this.dia = dia;
        this.imagen = imagen;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getHora() {
        return hora;
    }

    public  String getDia(){
        return dia;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public int getImagen() {
        return imagen;
    }
}