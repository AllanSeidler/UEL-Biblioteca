package com.es.biblioteca;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class AlunoCadastroTest {

	private static final String NOME_TESTE = "Aluno Teste Cadastro";

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private JdbcTemplate jdbc;

	@AfterEach
	void limparAlunoDeTeste() {
		jdbc.update("DELETE FROM Aluno WHERE nome = ?", NOME_TESTE);
	}

	@Test
	void paginaDeCadastroMostraCamposDoFormulario() throws Exception {
		mockMvc.perform(get("/alunos/cadastro"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Cadastro de aluno")))
				.andExpect(content().string(containsString("name=\"matricula\"")))
				.andExpect(content().string(containsString("name=\"nome\"")))
				.andExpect(content().string(containsString("name=\"cpf\"")))
				.andExpect(content().string(containsString("name=\"endereco\"")))
				.andExpect(content().string(containsString("action=\"/alunos\"")));
	}

	@Test
	void postCadastroInsereAlunoNoBanco() throws Exception {
		mockMvc.perform(post("/alunos")
						.header("Origin", "http://localhost")
						.param("matricula", "209900001")
						.param("nome", NOME_TESTE)
						.param("cpf", "000.111.222-33")
						.param("endereco", "Rua dos Testes, 10"))
				.andExpect(status().is3xxRedirection())
				.andExpect(redirectedUrl("/alunos/cadastro"));

		Integer quantidade = jdbc.queryForObject(
				"SELECT COUNT(*) FROM Aluno WHERE nome = ? AND matricula = ? AND cpf = ? AND endereco = ?",
				Integer.class,
				NOME_TESTE, 209900001, "000.111.222-33", "Rua dos Testes, 10");

		assertThat(quantidade).isEqualTo(1);
	}

	@Test
	void postCadastroSemCamposNaoInsereAluno() throws Exception {
		Integer quantidadeAntes = jdbc.queryForObject("SELECT COUNT(*) FROM Aluno", Integer.class);

		mockMvc.perform(post("/alunos")
						.header("Origin", "http://localhost")
						.param("matricula", "")
						.param("nome", "")
						.param("cpf", "")
						.param("endereco", ""))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Preencha matricula, nome, CPF e endereço.")));

		Integer quantidadeDepois = jdbc.queryForObject("SELECT COUNT(*) FROM Aluno", Integer.class);

		assertThat(quantidadeDepois).isEqualTo(quantidadeAntes);
	}

	@Test
	void postCadastroComMatriculaForaDoIntervaloMostraErro() throws Exception {
		mockMvc.perform(post("/alunos")
						.header("Origin", "http://localhost")
						.param("matricula", "2147483648")
						.param("nome", NOME_TESTE)
						.param("cpf", "000.111.222-33")
						.param("endereco", "Rua dos Testes, 10"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Dados inválidos.")));
	}

	@Test
	void postCadastroComOrigemDiferenteEhRejeitado() throws Exception {
		mockMvc.perform(post("/alunos")
						.header("Origin", "https://example.com")
						.param("matricula", "209900001")
						.param("nome", NOME_TESTE)
						.param("cpf", "000.111.222-33")
						.param("endereco", "Rua dos Testes, 10"))
				.andExpect(status().isForbidden());
	}

	@Test
	void postExclusaoSemOrigemEhRejeitado() throws Exception {
		mockMvc.perform(post("/alunos/1/excluir"))
				.andExpect(status().isForbidden());
	}
}
