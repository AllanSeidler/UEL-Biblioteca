package com.es.biblioteca.controller;

import com.es.biblioteca.dao.AreaDAO;
import com.es.biblioteca.dao.AutorDAO;
import com.es.biblioteca.model.Area;
import com.es.biblioteca.model.Autor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AutorController {
    private final AutorDAO autorDAO;

    public AutorController(AutorDAO autorDAO) {
        this.autorDAO = autorDAO;
    }

    @GetMapping("/livros/cadastro-autor")
    public String cadastroAutor(Model model){
        model.addAttribute("autor", new Autor());

        return "livros/cadastro-autor";
    }

    @PostMapping("/livros/cadastro-autor")
    public String salvarAutor(@ModelAttribute("autor") Autor autor) {
        if (autor.getNome() == null || autor.getNome().isBlank()
                || autor.getSobrenome() == null || autor.getSobrenome().isBlank()
                || autor.getTitulacao() == null || autor.getTitulacao().isBlank()) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST,
                    "Preencha nome, sobrenome e titulação.");
        }
        autorDAO.inserir(autor);

        return "redirect:/livros/cadastro-autor";
    }
}
