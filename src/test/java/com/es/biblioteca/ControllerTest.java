package com.es.biblioteca;

import com.es.biblioteca.controller.HomeController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(HomeController.class)
class ControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void homeListsAvailableLinks() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(content().string(containsString("Sistema de Biblioteca")))
				.andExpect(content().string(containsString("/alunos")))
				.andExpect(content().string(containsString("/alunos/cadastro")))
				.andExpect(content().string(containsString("/livros")))
				.andExpect(content().string(containsString("/livros/cadastro-livro")))
				.andExpect(content().string(containsString("/livros/cadastro-titulo")))
				.andExpect(content().string(containsString("/livros/cadastro-autor")))
				.andExpect(content().string(containsString("/livros/cadastro-area")));
	}

}
