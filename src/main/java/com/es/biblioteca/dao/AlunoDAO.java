package com.es.biblioteca.dao;

import com.es.biblioteca.model.Aluno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class AlunoDAO {

	@PersistenceContext
	private EntityManager entityManager;

	@Transactional
	public void inserir(Aluno aluno) {
		entityManager.persist(aluno);
	}

	@Transactional(readOnly = true)
	public List<Aluno> listar() {
		return entityManager
				.createQuery("select a from Aluno a order by a.nome", Aluno.class)
				.getResultList();
	}

	@Transactional
	public boolean excluir(Integer id) {
		Aluno aluno = entityManager.find(Aluno.class, id);
		if (aluno == null) {
			return false;
		}
		entityManager.remove(aluno);
		return true;
	}
}
