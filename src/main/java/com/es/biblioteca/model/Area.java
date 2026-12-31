package com.es.biblioteca.model;

import jakarta.persistence.*;

@Entity
@Table(name="Area")
public class Area {

    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    Integer id;

    String nome;
    String descricao;

    public Area(){}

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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
