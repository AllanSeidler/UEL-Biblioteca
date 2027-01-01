package com.es.biblioteca.model;

import jakarta.persistence.*;

@Entity
@Table(name="livro")
public class Livro {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Integer id;

    @ManyToOne
    @JoinColumn(name = "titulo_id",  nullable = false)
    Titulo titulo;

    boolean exemplarBiblioteca;
    boolean disponivel;


    public Livro(){}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

