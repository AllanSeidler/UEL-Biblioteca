package com.es.biblioteca.dao;

import com.es.biblioteca.model.Autor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
public class AutorDAO {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void inserir(Autor autor){
        entityManager.persist(autor);
    }
}
