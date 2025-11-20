package com.br.lwg.ecommerce_backend.controlador;

import com.br.lwg.ecommerce_backend.dto.produto.ProdutoCriarDTO;
import com.br.lwg.ecommerce_backend.dto.produto.ProdutoDTO;
import com.br.lwg.ecommerce_backend.servico.ProdutoServico;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints de produtos:
 * GET público
 * Demais operações somente ADMIN.
 */
@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProdutoControlador {

    private final ProdutoServico produtoServico;

    @GetMapping
    public List<ProdutoDTO> listar() {
        return produtoServico.listar();
    }

    @GetMapping("/{id}")
    public ProdutoDTO obter(@PathVariable Long id) {
        return produtoServico.obter(id);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public ProdutoDTO criar(@Valid @RequestBody ProdutoCriarDTO dto) {
        return produtoServico.criar(dto);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ProdutoDTO atualizar(@PathVariable Long id, @Valid @RequestBody ProdutoCriarDTO dto) {
        return produtoServico.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        produtoServico.remover(id);
    }
}