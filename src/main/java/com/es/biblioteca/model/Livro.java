package com.es.biblioteca.model;

public class Livro {
    Titulo titulo;
    boolean exemplarBiblioteca;
    boolean disponivel;

    public Livro(){}

    public int verPrazo() {
        return titulo.getPrazo();
    }
    public boolean verificaLivro() {
        return !exemplarBiblioteca && disponivel;
    }

    public Titulo getTitulo() {
        return titulo;
    }

    public void setTitulo(Titulo titulo) {
        this.titulo = titulo;
    }

    public boolean isExemplarBiblioteca() {
        return exemplarBiblioteca;
    }

    public void setExemplarBiblioteca(boolean exemplarBiblioteca) {
        this.exemplarBiblioteca = exemplarBiblioteca;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }
}

