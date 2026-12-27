package com.es.biblioteca.model;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;


public class Emprestimo {

	Date dataEmprestimo = new Date();
	Date dataPrevista = new Date();
	float multa;
	boolean atraso;
	Date dataDevolucao;
	float valor;



	//Cada emprestimo tem um conjunto de itens
    List<ItemEmprestimo> itemEmprestimo = new ArrayList<>();
	
	public Date getDataEmprestimo() {
		return dataEmprestimo;
	}

	public void setDataEmprestimo(Date dataEmprestimo) {
		this.dataEmprestimo = dataEmprestimo;
	}


	// Esse método será substituído/modificado
	// Metodo respons�vel por realizar o empr�stimo
    public boolean emprestar(List<Livro> livros) {
		//Para o n�mero de livros a ser emprestado
		//Adiciona um novo item no cojunto de items, e passa o livro a ser associado a ele
		for (Livro livro : livros) itemEmprestimo.add(new ItemEmprestimo(livro));


		//Chama o metodo para calcular a data de devolu��o caso tenha pelo menos
		// 	um livro que possa ser emprestado
		CalculaDataDevolucao();
		System.out.print("\nNumero de Livros Emprestados: "+this.itemEmprestimo.size());
		System.out.print("\nData de Empr�stimo: "+this.dataEmprestimo);
		System.out.print("\nData de Devolu��o: "+this.dataPrevista);
		return true;
	}
    
	private Date CalculaDataDevolucao() {
		Date date = new Date();
		Date data_aux;

        for (ItemEmprestimo value : itemEmprestimo) {
            data_aux = value.calculaDataDevolucao(date);
            if (dataPrevista.compareTo(data_aux) < 0)
                dataPrevista = data_aux;
        }
		if(itemEmprestimo.size()>2) {
			int tam = itemEmprestimo.size()-2;
			Calendar calendar = Calendar.getInstance();
			calendar.setTime(dataPrevista);
			calendar.add(Calendar.DATE, (tam*2));
	        dataPrevista = calendar.getTime();
		}
        for (ItemEmprestimo value : itemEmprestimo) value.setDataDevolucao(dataPrevista);
		
		return dataPrevista;
	}
}