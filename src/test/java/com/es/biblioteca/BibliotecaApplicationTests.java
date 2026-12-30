package com.es.biblioteca;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BibliotecaApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void schemaContainsExpectedTables(@Autowired JdbcTemplate jdbc) {
		var tables = jdbc.queryForList("""
				SELECT TABLE_NAME FROM information_schema.TABLES
				WHERE TABLE_SCHEMA = 'biblioteca' AND TABLE_TYPE = 'BASE TABLE'
				""", String.class);

		assertThat(tables).contains(
				"Aluno", "Area", "Autor", "Debito", "Emprestimo",
				"ItemEmprestimo", "Livro", "Reserva", "Titulo", "TituloAutor");
	}

}
