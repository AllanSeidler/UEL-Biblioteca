package com.es.biblioteca.model;

import java.util.Date;

public class Debito {

	private float valor;
	private Date data;

	// Esse atributo não existe no diagrama de classes
	private int codigoAluno;


	public Debito(int aluno){
		this.codigoAluno = aluno;
	}

	// Esse método será substituído/modificado
	public boolean verificaDebito() {
		//codigo aleatorio para definir se o aluno tem d�bito
		//� necess�rio fazer a verifica��o de forma persistente
		return this.codigoAluno != 4;
	}
}