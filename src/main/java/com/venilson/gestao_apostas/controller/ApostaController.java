package com.venilson.gestao_apostas.controller;

import com.venilson.gestao_apostas.apostas.Aposta;
import com.venilson.gestao_apostas.dto.ApostaDTO;
import com.venilson.gestao_apostas.repositories.ApostaRepository;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/apostas")
public class ApostaController {
    private final ApostaRepository apostaRepository;

    public ApostaController(ApostaRepository apostaRepository) {
        this.apostaRepository = apostaRepository;
    }

    @PostMapping
    public Aposta criarAposta(@RequestBody ApostaDTO apostaDTO) {
        return apostaRepository.save(new Aposta(apostaDTO));
    }
}
