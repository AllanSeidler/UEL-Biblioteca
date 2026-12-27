package com.es.biblioteca.model;

public class Livro {
    Titulo titulo;
    boolean exemplarBiblioteca;
    boolean disponivel;

    // Esse método será substituído/modificado
    public Livro(int codigo) {
        //inst�ncia um titulo e o associa ao livro
        titulo = new Titulo(codigo);
        exemplarBiblioteca = codigo == 1; // s� para definir qual vai ser o exemplar

    }

    public int verPrazo() {
        return titulo.getPrazo();
    }


    public boolean verificaLivro() {
        return !exemplarBiblioteca;
    }
}

