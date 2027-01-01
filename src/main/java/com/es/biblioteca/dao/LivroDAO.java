package com.es.biblioteca.dao;

import com.es.biblioteca.model.Livro;
import com.es.biblioteca.model.Titulo;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LivroDAO {
    @PersistenceContext
    private EntityManager entityManager;

    @Transactional
    public void inserir(Livro livro){
        entityManager.persist(livro);
    }

    @Transactional
    public List<Livro> listar(){
        return entityManager.createQuery(
                "select distinct l from Livro l join fetch l.titulo t join fetch t.area left join fetch t.autores order by l.id",
                Livro.class).getResultList();
    }
}
