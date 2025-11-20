package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.entidade.*;
import com.br.lwg.ecommerce_backend.excecao.RequisicaoInvalidaException;
import com.br.lwg.ecommerce_backend.repositorio.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CarrinhoServicoTeste {

    private UsuarioRepositorio usuarioRepositorio;
    private CarrinhoRepositorio carrinhoRepositorio;
    private ItemCarrinhoRepositorio itemCarrinhoRepositorio;
    private ProdutoRepositorio produtoRepositorio;
    private PedidoRepositorio pedidoRepositorio;
    private ItemPedidoRepositorio itemPedidoRepositorio;
    private CarrinhoServico carrinhoServico;

    @BeforeEach
    void setUp() {
        usuarioRepositorio = mock(UsuarioRepositorio.class);
        carrinhoRepositorio = mock(CarrinhoRepositorio.class);
        itemCarrinhoRepositorio = mock(ItemCarrinhoRepositorio.class);
        produtoRepositorio = mock(ProdutoRepositorio.class);
        pedidoRepositorio = mock(PedidoRepositorio.class);
        itemPedidoRepositorio = mock(ItemPedidoRepositorio.class);
        carrinhoServico = new CarrinhoServico(usuarioRepositorio, carrinhoRepositorio,
                itemCarrinhoRepositorio, produtoRepositorio, pedidoRepositorio, itemPedidoRepositorio);
    }

    @Test
    void adicionarItemQuantidadeInvalida() {
        assertThrows(RequisicaoInvalidaException.class,
                () -> carrinhoServico.adicionarItem("email@x.com", 1L, 0));
    }

    @Test
    void adicionarItemSucesso() {
        Usuario u = Usuario.builder().id(1L).email("user@ex.com").nome("User").papel(Papel.USER).habilitado(true).build();
        Produto p = Produto.builder().id(10L).nome("Produto").preco(new BigDecimal("50.00")).estoque(100).ativo(true).build();
        Carrinho c = Carrinho.builder().id(20L).usuario(u).build();

        when(usuarioRepositorio.findByEmail("user@ex.com")).thenReturn(Optional.of(u));
        when(produtoRepositorio.findById(10L)).thenReturn(Optional.of(p));
        when(carrinhoRepositorio.findByUsuario(u)).thenReturn(Optional.of(c));
        when(carrinhoRepositorio.save(any(Carrinho.class))).thenAnswer(inv -> inv.getArgument(0));

        var dto = carrinhoServico.adicionarItem("user@ex.com", 10L, 2);
        assertEquals(1, dto.getItens().size());
        assertEquals(new BigDecimal("100.00"), dto.getTotal());
    }
}