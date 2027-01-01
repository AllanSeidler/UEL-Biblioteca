package com.es.biblioteca.controller;

import com.es.biblioteca.dao.LivroDAO;
import com.es.biblioteca.dao.TituloDAO;
import com.es.biblioteca.model.Area;
import com.es.biblioteca.model.Autor;
import com.es.biblioteca.model.Livro;
import com.es.biblioteca.model.Titulo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class LivroController {
    private final TituloDAO tituloDAO;
    private final LivroDAO livroDAO;

    public LivroController(TituloDAO tituloDAO,  LivroDAO livroDAO) {
        this.tituloDAO = tituloDAO;
        this.livroDAO = livroDAO;
    }

    @GetMapping("/livros/cadastro-livro")
    public String cadastroLivro(Model model){
        model.addAttribute("livro", new Livro());
        model.addAttribute("titulos", tituloDAO.listar());

        return "livros/cadastro-livro";
    }

    @PostMapping("/livros/cadastro-livro")
    public String salvarLivro(
            @ModelAttribute("titulo") Livro livro,
            @RequestParam("tituloId") Long tituloId) {


        Titulo titulo = tituloDAO.buscarPorId(tituloId);
        livro.setTitulo(titulo);

        livroDAO.inserir(livro);

        return "redirect:/livros/cadastro-livro";
    }

}
