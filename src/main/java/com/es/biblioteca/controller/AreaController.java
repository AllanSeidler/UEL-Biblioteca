package com.es.biblioteca.controller;

import com.es.biblioteca.model.Area;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AreaController {
    @GetMapping("/livros/cadastro-area")
    public String cadastroArea(Model model){
        model.addAttribute("area", new Area());

        return "livros/cadastro-area";
    }
}
