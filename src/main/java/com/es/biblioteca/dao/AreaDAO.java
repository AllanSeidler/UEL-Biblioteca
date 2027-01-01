package com.es.biblioteca.dao;

import com.es.biblioteca.model.Area;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AreaDAO {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void inserir(Area area){
        entityManager.persist(area);
    }

    @Transactional
    public Area buscarPorId(Long id){
        return entityManager.find(Area.class, id);
    }

    @Transactional
    public List<Area> listar() {
        return  entityManager.createQuery("select a from Area a order by a.nome", Area.class).getResultList();
    }
}
