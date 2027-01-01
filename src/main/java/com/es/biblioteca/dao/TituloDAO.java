package com.es.biblioteca.dao;

import com.es.biblioteca.model.Autor;
import com.es.biblioteca.model.Titulo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TituloDAO {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void inserir(Titulo titulo){
        entityManager.persist(titulo);
    }

    @Transactional
    public List<Titulo> listar(){
        return entityManager.createQuery("select t from Titulo t order by t.titulo", Titulo.class).getResultList();
    }

    @Transactional
    public Titulo buscarPorId(Long id){
        return  entityManager.find(Titulo.class, id);
    }
}
