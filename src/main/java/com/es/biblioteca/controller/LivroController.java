package com.es.biblioteca.controller;

import com.es.biblioteca.model.Area;
import com.es.biblioteca.model.Autor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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


}
