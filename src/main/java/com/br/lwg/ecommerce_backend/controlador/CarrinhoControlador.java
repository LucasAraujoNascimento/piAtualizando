package com.br.lwg.ecommerce_backend.controlador;

import com.br.lwg.ecommerce_backend.dto.carrinho.CarrinhoDTO;
import com.br.lwg.ecommerce_backend.servico.CarrinhoServico;
import jakarta.validation.constraints.Min;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Operações de carrinho disponíveis a USER e ADMIN.
 */
@RestController
@RequestMapping("/api/carrinho")
@RequiredArgsConstructor
@PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
public class CarrinhoControlador {

    private final CarrinhoServico carrinhoServico;

    @GetMapping
    public CarrinhoDTO obter(Authentication autenticacao) {
        return carrinhoServico.obterCarrinho(autenticacao.getName());
    }

    @PostMapping("/itens")
    @ResponseStatus(HttpStatus.CREATED)
    public CarrinhoDTO adicionar(@RequestBody AdicionarItemRequisicao req,
                                 Authentication autenticacao) {
        return carrinhoServico.adicionarItem(autenticacao.getName(), req.getProdutoId(), req.getQuantidade());
    }

    @PutMapping("/itens/{itemId}")
    public CarrinhoDTO atualizar(@PathVariable Long itemId,
                                 @RequestBody AtualizarItemRequisicao req,
                                 Authentication autenticacao) {
        return carrinhoServico.atualizarItem(autenticacao.getName(), itemId, req.getQuantidade());
    }

    @DeleteMapping("/itens/{itemId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long itemId, Authentication autenticacao) {
        carrinhoServico.removerItem(autenticacao.getName(), itemId);
    }

    @PostMapping("/finalizar")
    public Long finalizar(Authentication autenticacao) {
        return carrinhoServico.finalizar(autenticacao.getName());
    }

    @Data
    public static class AdicionarItemRequisicao {
        private Long produtoId;
        @Min(1)
        private Integer quantidade;
    }

    @Data
    public static class AtualizarItemRequisicao {
        @Min(1)
        private Integer quantidade;
    }
}