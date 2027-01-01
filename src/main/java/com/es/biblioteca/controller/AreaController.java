package com.es.biblioteca.controller;

import com.es.biblioteca.dao.AreaDAO;
import com.es.biblioteca.model.Area;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AreaController {
    private final AreaDAO areaDAO;

    public AreaController(AreaDAO areaDAO) {
        this.areaDAO = areaDAO;
    }

    @GetMapping("/livros/cadastro-area")
    public String cadastroArea(Model model){
        model.addAttribute("area", new Area());

        return "livros/cadastro-area";
    }


    @PostMapping("/livros/cadastro-area")
    public String salvarArea(@ModelAttribute("area") Area area) {
        if (area.getNome() == null || area.getNome().isBlank()
                || area.getDescricao() == null || area.getDescricao().isBlank()) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Preencha nome e descrição.");
        }
        areaDAO.inserir(area);

        return "redirect:/livros/cadastro-area";
    }
}
