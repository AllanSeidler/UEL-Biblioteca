package com.es.biblioteca.model;

import jakarta.persistence.*;

@Entity
@Table(name="Autor")
public class Autor {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Integer id;
    String nome;
    String sobrenome;
    String titulacao;

    public Autor(){}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getTitulacao() {
        return titulacao;
    }

    public void setTitulacao(String titulacao) {
        this.titulacao = titulacao;
    }
}
