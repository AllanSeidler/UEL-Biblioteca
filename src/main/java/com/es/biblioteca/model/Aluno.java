package com.es.biblioteca.model;

import java.util.List;

public class Aluno {
	int matricula;
	String nome;
	String cpf;
	String endereco;



	public Aluno(String nome) {
		this.nome = nome;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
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
