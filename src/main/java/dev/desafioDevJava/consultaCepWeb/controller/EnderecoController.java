package dev.desafioDevJava.consultaCepWeb.controller;

import dev.desafioDevJava.consultaCepWeb.model.Endereco;
import dev.desafioDevJava.consultaCepWeb.service.EnderecoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller

public class EnderecoController {

    private final EnderecoService enderecoService;

    public EnderecoController(EnderecoService enderecoService) {
        this.enderecoService = enderecoService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("anoAtual", LocalDate.now().getYear());
        return "index";
    }

    // Faz a busca do endereço com base no CEP
    @GetMapping("/buscar")
    public String buscarEndereco(@RequestParam("cep") String cep, Model model) {
        Endereco endereco = enderecoService.consultarEndereco(cep);

        if (endereco == null) {
            model.addAttribute("mensagemErro", "CEP inválido ou não encontrado.");
        } else {
            model.addAttribute("endereco", endereco);
        }

        model.addAttribute("anoAtual", LocalDate.now().getYear());
        return "index";
    }
}
