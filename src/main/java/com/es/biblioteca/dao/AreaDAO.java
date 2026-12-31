package com.es.biblioteca.dao;

import com.es.biblioteca.model.Area;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
public class AreaDAO {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void inserir(Area area){
        entityManager.persist(area);
    }
}
