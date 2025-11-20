package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.dto.produto.ProdutoCriarDTO;
import com.br.lwg.ecommerce_backend.entidade.Produto;
import com.br.lwg.ecommerce_backend.excecao.RecursoNaoEncontradoException;
import com.br.lwg.ecommerce_backend.repositorio.ProdutoRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProdutoServicoTeste {

    private ProdutoRepositorio produtoRepositorio;
    private ProdutoServico produtoServico;

    @BeforeEach
    void setUp() {
        produtoRepositorio = mock(ProdutoRepositorio.class);
        produtoServico = new ProdutoServico(produtoRepositorio);
    }

    @Test
    void criarProdutoSucesso() {
        ProdutoCriarDTO dto = new ProdutoCriarDTO();
        dto.setNome("Mouse Gamer");
        dto.setDescricao("Mouse óptico");
        dto.setPreco(new BigDecimal("199.90"));
        dto.setEstoque(50);
        dto.setUrlImagem("http://img.com/mouse.jpg");

        var dtoRetorno = produtoServico.criar(dto);

        assertEquals("Mouse Gamer", dtoRetorno.getNome());
        verify(produtoRepositorio).save(any(Produto.class));
    }

    @Test
    void obterProdutoNaoExistenteLanca404() {
        when(produtoRepositorio.findById(999L)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> produtoServico.obter(999L));
    }

    @Test
    void atualizarProdutoSucesso() {
        ProdutoCriarDTO dto = new ProdutoCriarDTO();
        dto.setNome("Teclado");
        dto.setDescricao("Teclado mecânico");
        dto.setPreco(new BigDecimal("450.00"));
        dto.setEstoque(20);
        dto.setUrlImagem("http://img.com/teclado.jpg");

        Produto existente = Produto.builder()
                .id(10L)
                .nome("Antigo")
                .descricao("Desc antiga")
                .preco(new BigDecimal("100.00"))
                .estoque(5)
                .urlImagem(null)
                .ativo(true)
                .build();

        when(produtoRepositorio.findById(10L)).thenReturn(Optional.of(existente));

        var atualizado = produtoServico.atualizar(10L, dto);

        assertEquals("Teclado", atualizado.getNome());
        assertEquals("Teclado mecânico", atualizado.getDescricao());
        assertEquals(new BigDecimal("450.00"), atualizado.getPreco());
        verify(produtoRepositorio).save(existente);
    }
}