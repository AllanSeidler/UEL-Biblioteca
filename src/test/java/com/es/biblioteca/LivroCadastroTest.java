package com.es.biblioteca;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class LivroCadastroTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbc;

    // Guarda o ID do exemplar criado pelo teste para removê-lo ao final.
    private Long idLivroTeste;

    @AfterEach
    void limparLivroDeTeste() {
        if (idLivroTeste != null) {
            jdbc.update("DELETE FROM Livro WHERE id = ?", idLivroTeste);
            idLivroTeste = null;
        }
    }

    @Test
    void paginaDeListagemMostraTabelaEDetalhesDosLivros() throws Exception {
        mockMvc.perform(get("/livros"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Livros cadastrados")))
                .andExpect(content().string(containsString("Código")))
                .andExpect(content().string(containsString("Título")))
                .andExpect(content().string(containsString("Disponibilidade")))
                .andExpect(content().string(containsString("Exemplar da biblioteca")))
                .andExpect(content().string(containsString("Mostrar detalhes")))
                .andExpect(content().string(containsString("Prazo")))
                .andExpect(content().string(containsString("Edição")))
                .andExpect(content().string(containsString("Autores")))
                .andExpect(content().string(containsString("filtroLivros")));
    }

    @Test
    void paginaDeCadastroMostraCamposDoFormulario() throws Exception {
        mockMvc.perform(get("/livros/cadastro-livro"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("Cadastro de livro")))
                .andExpect(content().string(containsString("name=\"tituloId\"")))
                .andExpect(content().string(containsString("name=\"disponivel\"")))
                .andExpect(content().string(containsString("name=\"exemplarBiblioteca\"")))
                .andExpect(content().string(containsString("action=\"/livros/cadastro-livro\"")));
    }

    @Test
    void postCadastroInsereLivroNoBanco() throws Exception {
        // O cadastro de um exemplar exige que já exista um título.
        List<Long> titulos = jdbc.queryForList(
                "SELECT id FROM Titulo ORDER BY id LIMIT 1", Long.class);

        Assumptions.assumeTrue(!titulos.isEmpty(),
                "O teste precisa de pelo menos um título cadastrado na tabela Titulo.");

        Long tituloId = titulos.get(0);
        Integer quantidadeAntes = jdbc.queryForObject(
                "SELECT COUNT(*) FROM Livro", Integer.class);
        if(quantidadeAntes==null) quantidadeAntes=0;


        mockMvc.perform(post("/livros/cadastro-livro")
                        .header("Origin", "http://localhost")
                        .param("tituloId", tituloId.toString())
                        .param("disponivel", "on")
                        .param("exemplarBiblioteca", "on"))
                .andExpect(status().is3xxRedirection());

        Integer quantidadeDepois = jdbc.queryForObject(
                "SELECT COUNT(*) FROM Livro", Integer.class);

        // Se houve inserção, registra o maior ID para remover somente o exemplar
        // criado por este teste no método limparLivroDeTeste().
        if (quantidadeDepois != null && quantidadeDepois > quantidadeAntes) {
            idLivroTeste = jdbc.queryForObject(
                    "SELECT MAX(id) FROM Livro", Long.class);
        }

        assertThat(quantidadeDepois).isEqualTo(quantidadeAntes + 1);
    }
}
