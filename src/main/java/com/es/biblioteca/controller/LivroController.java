package com.es.biblioteca.controller;

import com.es.biblioteca.model.Area;
import com.es.biblioteca.model.Autor;
import com.es.biblioteca.model.Titulo;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class LivroController {

    @GetMapping("/livros/cadastro-autor")
    public String cadastroAutor(Model model){
        model.addAttribute("autor", new Autor());

        return "livros/cadastro-autor";
    }

    @GetMapping("/livros/cadastro-area")
    public String cadastroArea(Model model){
        model.addAttribute("area", new Area());

        return "livros/cadastro-area";
    }

    @GetMapping("/livros/cadastro-titulo")
    public String cadastroTitulo(Model model){
        model.addAttribute("titulo", new Titulo());
        model.addAttribute("autores", new ArrayList<Autor>());
        model.addAttribute("areas", new ArrayList<Area>());

        return "livros/cadastro-titulo";
    }

}
