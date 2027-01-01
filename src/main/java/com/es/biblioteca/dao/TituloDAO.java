package com.es.biblioteca.dao;

import com.es.biblioteca.model.Autor;
import com.es.biblioteca.model.Titulo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
public class TituloDAO {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void inserir(Titulo titulo){
        entityManager.persist(titulo);
    }
}
