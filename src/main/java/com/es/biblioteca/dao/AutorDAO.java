package com.es.biblioteca.dao;

import com.es.biblioteca.model.Autor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AutorDAO {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void inserir(Autor autor){
        entityManager.persist(autor);
    }

    @Transactional
    public List<Autor> listar(){
        return entityManager.createQuery("select a from Autor a order by a.nome",Autor.class).getResultList();
    }

    @Transactional
    public Autor buscarPorId(Long idAutor){
        return entityManager.find(Autor.class, idAutor);
    }
}
