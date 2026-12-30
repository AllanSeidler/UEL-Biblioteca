package com.es.biblioteca.controller;

import com.es.biblioteca.dao.AlunoDAO;
import com.es.biblioteca.model.Aluno;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.net.URI;
import java.net.URISyntaxException;

import static org.springframework.http.HttpStatus.FORBIDDEN;

@Controller
public class AlunoController {

	private static final String CADASTRO_VIEW = "alunos/cadastro";
	private static final String LISTA_VIEW = "alunos/lista";
	private static final String CADASTRO_REDIRECT = "redirect:/alunos/cadastro";
	private static final String LISTA_REDIRECT = "redirect:/alunos";

	private final AlunoDAO alunoDAO;

	public AlunoController(AlunoDAO alunoDAO) {
		this.alunoDAO = alunoDAO;
	}

	@GetMapping("/alunos")
	public String listar(Model model) {
		model.addAttribute("alunos", alunoDAO.listar());
		return LISTA_VIEW;
	}

	@GetMapping("/alunos/cadastro")
	public String cadastro(Model model) {
		return mostrarCadastro(model, new Aluno());
	}

	@PostMapping("/alunos")
	public String cadastrar(@ModelAttribute Aluno aluno, BindingResult bindingResult, Model model,
			RedirectAttributes redirectAttributes, HttpServletRequest request) {
		validarOrigem(request);
		if (bindingResult.hasErrors()) {
			model.addAttribute("erro", "Dados inválidos.");
			return mostrarCadastro(model, aluno);
		}

		if (!camposPreenchidos(aluno)) {
			model.addAttribute("erro", "Preencha matricula, nome, CPF e endereço.");
			return mostrarCadastro(model, aluno);
		}

		try {
			alunoDAO.inserir(aluno);
		} catch (RuntimeException ex) {
			model.addAttribute("erro", "Não foi possível cadastrar o aluno.");
			return mostrarCadastro(model, aluno);
		}

		redirectAttributes.addFlashAttribute("sucesso", "Aluno cadastrado com sucesso.");
		return CADASTRO_REDIRECT;
	}

	@PostMapping("/alunos/{id}/excluir")
	public String excluir(@PathVariable Integer id, RedirectAttributes redirectAttributes,
			HttpServletRequest request) {
		validarOrigem(request);
		try {
			if (alunoDAO.excluir(id)) {
				redirectAttributes.addFlashAttribute("sucesso", "Aluno excluído com sucesso.");
			} else {
				redirectAttributes.addFlashAttribute("erro", "Aluno não encontrado.");
			}
		} catch (RuntimeException ex) {
			redirectAttributes.addFlashAttribute("erro", "Não foi possível excluir o aluno.");
		}
		return LISTA_REDIRECT;
	}

	private void validarOrigem(HttpServletRequest request) {
		String originHeader = request.getHeader("Origin");
		if (originHeader == null) {
			throw new ResponseStatusException(FORBIDDEN);
		}

		try {
			URI origin = new URI(originHeader);
			URI requestOrigin = new URI(request.getScheme(), null, request.getServerName(),
					request.getServerPort(), null, null, null);
			if (origin.getHost() == null || origin.getRawUserInfo() != null
					|| origin.getRawPath() != null && !origin.getRawPath().isEmpty()
					|| origin.getRawQuery() != null || origin.getRawFragment() != null
					|| origin.getScheme() == null
					|| !origin.getScheme().equalsIgnoreCase(requestOrigin.getScheme())
					|| !origin.getHost().equalsIgnoreCase(requestOrigin.getHost())
					|| effectivePort(origin) != effectivePort(requestOrigin)) {
				throw new ResponseStatusException(FORBIDDEN);
			}
		} catch (URISyntaxException ex) {
			throw new ResponseStatusException(FORBIDDEN);
		}
	}

	private int effectivePort(URI uri) {
		if (uri.getPort() != -1) {
			return uri.getPort();
		}
		return "https".equalsIgnoreCase(uri.getScheme()) ? 443 : 80;
	}

	private String mostrarCadastro(Model model, Aluno aluno) {
		model.addAttribute("aluno", aluno);
		return CADASTRO_VIEW;
	}

	private boolean camposPreenchidos(Aluno aluno) {
		return aluno.getMatricula() != null
				&& preenchido(aluno.getNome())
				&& preenchido(aluno.getCpf())
				&& preenchido(aluno.getEndereco());
	}

	private boolean preenchido(String valor) {
		return valor != null && !valor.isBlank();
	}
}
