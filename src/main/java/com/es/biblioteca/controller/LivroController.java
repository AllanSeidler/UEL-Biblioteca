package com.es.biblioteca.controller;

import com.es.biblioteca.model.Area;
import com.es.biblioteca.model.Livro;
import com.es.biblioteca.model.Titulo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;

@Controller
public class LivroController {


    @GetMapping("/livros/cadastro-livro")
    public String cadastroLivro(Model model){
        model.addAttribute("livro", new Livro());
        model.addAttribute("titulos", new ArrayList<Titulo>());

        return "livros/cadastro-livro";
    }


}
