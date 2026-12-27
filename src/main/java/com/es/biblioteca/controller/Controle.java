package com.es.biblioteca.controller;

import com.es.biblioteca.model.Aluno;
import com.es.biblioteca.model.Livro;

import java.util.ArrayList;
import java.util.List;

/* Renomear e colocar no padrão do framework
Será necessário realizar diversas modificações
*/

public class Controle {
	public boolean emprestar(String aluno, int[] codigos, int num) {
		boolean retorno=true;
	  	/*Aqui voc� deve instaciar um objeto aluno*/
	  	Aluno a = new Aluno(aluno);
	  
		//Verifica se o aluno existe
		if (!a.verificaAluno()) {
		  System.out.println("Aluno Inexistente");
		  retorno = false;
		}
		//Verifica se o aluno possui algum Debito
		if (!a.verificaDebito()) {
		  System.out.println("Aluno em Debito");
		  retorno = false;
		}

		//Caso o aluno n�o tenha d�bitos e exista
		if(retorno) {
			//Cria um conjunto de livros
			List<Livro> livros = new ArrayList<Livro>();
			for(int i=0; i< num;i++) {
				Livro l = new Livro(codigos[i]);

				/*Para cada livro verifica se � exemplar da biblioteca
				e s� deixar� emprestar os livros que n�o s�o */
				if(l.verificaLivro()) livros.add(l);
			}

			retorno = a.emprestar(livros);
			return retorno;
	  	}
	  else
		  return retorno;
  }
}