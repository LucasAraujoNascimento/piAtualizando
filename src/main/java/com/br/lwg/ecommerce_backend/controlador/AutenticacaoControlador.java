package com.br.lwg.ecommerce_backend.controlador;

import com.br.lwg.ecommerce_backend.dto.autenticacao.AutenticacaoRespostaDTO;
import com.br.lwg.ecommerce_backend.dto.autenticacao.LoginRequisicaoDTO;
import com.br.lwg.ecommerce_backend.dto.autenticacao.RegistroRequisicaoDTO;
import com.br.lwg.ecommerce_backend.servico.AutenticacaoServico;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

/**
 * Endpoints públicos para registro e login.
 */
@RestController
@RequestMapping("/api/autenticacao")
@RequiredArgsConstructor
public class AutenticacaoControlador {

    private final AutenticacaoServico autenticacaoServico;

    @PostMapping("/registrar")
    @ResponseStatus(HttpStatus.CREATED)
    public AutenticacaoRespostaDTO registrar(@Valid @RequestBody RegistroRequisicaoDTO dto) {
        return autenticacaoServico.registrar(dto);
    }

    @PostMapping("/login")
    public AutenticacaoRespostaDTO login(@Valid @RequestBody LoginRequisicaoDTO dto) {
        return autenticacaoServico.login(dto);
    }
}