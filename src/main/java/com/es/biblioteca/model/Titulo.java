package com.es.biblioteca.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name="Titulo")
public class Titulo {
	@Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
	Integer id;
	String titulo;
	int prazo;
	int edicao;
	int ano;

	@ManyToOne
	@JoinColumn(name = "area_id",  nullable = false)
	Area area;

	@ManyToMany
	@JoinTable(
			name="TituloAutor",
			joinColumns = @JoinColumn(name="titulo_id"),
			inverseJoinColumns = @JoinColumn(name = "autor_id")
	)
	List<Autor> autores;


	public Titulo() {}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public int getPrazo() {
		return prazo;
	}

	public void setPrazo(int prazo) {
		this.prazo = prazo;
	}

	public int getEdicao() {
		return edicao;
	}

	public void setEdicao(int edicao) {
		this.edicao = edicao;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public Area getArea() {
		return area;
	}

	public void setArea(Area area) {
		this.area = area;
	}

	public List<Autor> getAutores() {
		return autores;
	}

	public void setAutores(List<Autor> autores) {
		this.autores = autores;
	}
}