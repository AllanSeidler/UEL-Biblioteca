package com.es.biblioteca.controller;

import com.es.biblioteca.dao.AreaDAO;
import com.es.biblioteca.dao.AutorDAO;
import com.es.biblioteca.dao.TituloDAO;
import com.es.biblioteca.model.Area;
import com.es.biblioteca.model.Autor;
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
public class TituloController {
    private final TituloDAO tituloDAO;
    private final AutorDAO autorDAO;
    private final AreaDAO areaDAO;

    public TituloController(TituloDAO tituloDAO, AutorDAO autorDAO, AreaDAO areaDAO) {
        this.tituloDAO = tituloDAO;
        this.autorDAO = autorDAO;
        this.areaDAO = areaDAO;
    }

    @GetMapping("/livros/cadastro-titulo")
    public String cadastroTitulo(Model model){
        model.addAttribute("titulo", new Titulo());
        model.addAttribute("autores", autorDAO.listar());
        model.addAttribute("areas", areaDAO.listar());

        return "livros/cadastro-titulo";
    }

    @PostMapping("/livros/cadastro-titulo")
    public String salvarTitulo(
            @ModelAttribute("titulo") Titulo titulo,
            @RequestParam("areaId") Long areaId,
            @RequestParam(value = "autoresIds")
            List<Long> autoresIds) {

        Area area = areaDAO.buscarPorId(areaId);
        if (area == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST, "Área não encontrada.");
        }
        titulo.setArea(area);

        List<Autor> autores = new ArrayList<>();

        if (autoresIds != null) {
            for (Long autorId : autoresIds) {
                Autor autor = autorDAO.buscarPorId(autorId);
                if (autor == null) {
                    throw new org.springframework.web.server.ResponseStatusException(
                            org.springframework.http.HttpStatus.BAD_REQUEST, "Autor não encontrado.");
                }
                autores.add(autor);
            }
        }

        titulo.setAutores(autores);

        tituloDAO.inserir(titulo);

        return "redirect:/livros/cadastro-titulo";
    }
}
