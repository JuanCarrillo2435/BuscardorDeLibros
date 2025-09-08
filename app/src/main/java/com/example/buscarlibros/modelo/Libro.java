package com.example.buscarlibros.modelo;

public class Libro {
    String titulo;
    String autor;
    String genero;
    String detalle;
    int foto;


    public Libro(String titulo, String autor, String genero, String detalle, int foto) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.detalle = detalle;
        this.foto = foto;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public int getFoto() {
        return foto;
    }

    public void setFoto(int foto) {
        this.foto = foto;
    }
}
