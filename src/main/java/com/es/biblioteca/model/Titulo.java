package com.es.biblioteca.model;

public class Titulo {
	String titulo;
	int prazo;
	int edicao;
	int ano;

	public Titulo(int codigo)
{
	this.prazo = codigo+1;
}

	public int getPrazo() {
	return prazo;
}
}