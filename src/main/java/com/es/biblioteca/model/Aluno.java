package com.es.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.List;

@Entity
@Table(name = "Aluno")
public class Aluno {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer id;
	Integer matricula;
	String nome;
	String cpf;
	String endereco;



	public Aluno() {
	}

	public Aluno(String nome) {
		this.nome = nome;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public Integer getMatricula() {
		return matricula;
	}

	public void setMatricula(Integer matricula) {
		this.matricula = matricula;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	// Esse método será substituído/modificado
	public boolean verificaAluno() {
		//Se o RA � null � retorna erro - m�todo aleat�rio
		return !this.nome.equals("10");
	}

	// Esse método será substituído/modificado
	public boolean verificaDebito() {
		//instancia um objeto d�bito
		Debito debito = new Debito(Integer.parseInt(this.nome));
		return debito.verificaDebito();

	}

	//Metodo que delega a funcionalidade de emprestar para a classe emprestimo
	public boolean emprestar(List<Livro> livros) {
		/* Aqui voc� deve intanciar um objeto emprestimo */
		Emprestimo emprestimo = new Emprestimo();


		return emprestimo.emprestar(livros);
	}
}
