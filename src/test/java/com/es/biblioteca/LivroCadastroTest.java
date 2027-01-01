package com.es.biblioteca;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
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
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class LivroCadastroTest {

    private static final String AREA_TESTE = "Area Teste Livro Cadastro";
    private static final String AUTOR_NOME_TESTE = "AutorTeste";
    private static final String AUTOR_SOBRENOME_TESTE = "LivroCadastro";
    private static final String TITULO_TESTE = "Titulo Teste Livro Cadastro";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private JdbcTemplate jdbc;

    private Long idAreaTeste;
    private Long idAutorTeste;
    private Long idTituloTeste;
    private Long idLivroTeste;

    @BeforeEach
    void prepararLivroDeTeste() {
        jdbc.update("INSERT INTO Area (nome, descricao) VALUES (?, ?)", AREA_TESTE, "Area usada pelos testes de livro");
        idAreaTeste = jdbc.queryForObject("SELECT id FROM Area WHERE nome = ?", Long.class, AREA_TESTE);

        jdbc.update(
                "INSERT INTO Autor (nome, sobrenome, titulacao) VALUES (?, ?, ?)",
                AUTOR_NOME_TESTE, AUTOR_SOBRENOME_TESTE, "Teste");
        idAutorTeste = jdbc.queryForObject(
                "SELECT id FROM Autor WHERE nome = ? AND sobrenome = ?",
                Long.class, AUTOR_NOME_TESTE, AUTOR_SOBRENOME_TESTE);

        jdbc.update(
                "INSERT INTO Titulo (titulo, prazo, edicao, ano, area_id) VALUES (?, ?, ?, ?, ?)",
                TITULO_TESTE, 7, 1, 2024, idAreaTeste);
        idTituloTeste = jdbc.queryForObject("SELECT id FROM Titulo WHERE titulo = ?", Long.class, TITULO_TESTE);

        jdbc.update("INSERT INTO TituloAutor (titulo_id, autor_id) VALUES (?, ?)", idTituloTeste, idAutorTeste);

        jdbc.update(
                "INSERT INTO Livro (disponivel, exemplarBiblioteca, titulo_id) VALUES (?, ?, ?)",
                true, true, idTituloTeste);
        idLivroTeste = jdbc.queryForObject(
                "SELECT MAX(id) FROM Livro WHERE titulo_id = ?", Long.class, idTituloTeste);
    }

    @AfterEach
    void limparDadosDeTeste() {
        if (idTituloTeste != null) {
            jdbc.update("DELETE FROM Livro WHERE titulo_id = ?", idTituloTeste);
            jdbc.update("DELETE FROM TituloAutor WHERE titulo_id = ?", idTituloTeste);
            jdbc.update("DELETE FROM Titulo WHERE id = ?", idTituloTeste);
        }
        if (idAutorTeste != null) {
            jdbc.update("DELETE FROM Autor WHERE id = ?", idAutorTeste);
        }
        if (idAreaTeste != null) {
            jdbc.update("DELETE FROM Area WHERE id = ?", idAreaTeste);
        }
        idLivroTeste = null;
        idTituloTeste = null;
        idAutorTeste = null;
        idAreaTeste = null;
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
                .andExpect(content().string(containsString("filtroLivros")))
                .andExpect(content().string(containsString(TITULO_TESTE)));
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
        Integer quantidadeAntes = jdbc.queryForObject(
                "SELECT COUNT(*) FROM Livro", Integer.class);
        if (quantidadeAntes == null) quantidadeAntes = 0;

        mockMvc.perform(post("/livros/cadastro-livro")
                        .header("Origin", "http://localhost")
                        .param("tituloId", idTituloTeste.toString())
                        .param("disponivel", "on")
                        .param("exemplarBiblioteca", "on"))
                .andExpect(status().is3xxRedirection());

        Integer quantidadeDepois = jdbc.queryForObject(
                "SELECT COUNT(*) FROM Livro", Integer.class);

        assertThat(quantidadeDepois).isEqualTo(quantidadeAntes + 1);
    }
}
