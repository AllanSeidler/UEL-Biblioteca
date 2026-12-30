package com.es.biblioteca.controller;

import com.es.biblioteca.model.Aluno;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AlunoController {

	@GetMapping("/alunos/cadastro")
	public String cadastro(Model model) {
		model.addAttribute("aluno", new Aluno());
		return "alunos/cadastro";
	}
}
