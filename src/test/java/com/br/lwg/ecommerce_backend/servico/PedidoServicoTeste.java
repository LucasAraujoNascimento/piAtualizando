package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.entidade.*;
import com.br.lwg.ecommerce_backend.excecao.RecursoNaoEncontradoException;
import com.br.lwg.ecommerce_backend.repositorio.PedidoRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PedidoServicoTeste {

    private PedidoRepositorio pedidoRepositorio;
    private PedidoServico pedidoServico;

    @BeforeEach
    void setUp() {
        pedidoRepositorio = mock(PedidoRepositorio.class);
        pedidoServico = new PedidoServico(pedidoRepositorio);
    }

    @Test
    void buscarPedidoNaoExistente() {
        when(pedidoRepositorio.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> pedidoServico.buscarPorId(1L));
    }

    @Test
    void buscarPedidoSucesso() {
        Usuario u = Usuario.builder().id(1L).email("a@b.com").nome("A").papel(Papel.USER).habilitado(true).build();
        Produto prod = Produto.builder().id(5L).nome("Item").preco(new BigDecimal("10.00")).estoque(100).ativo(true).build();
        Pedido pedido = Pedido.builder().id(99L).usuario(u).status("CRIADO").build();
        pedido.setItens(List.of(
                ItemPedido.builder().id(7L).pedido(pedido).produto(prod).quantidade(2).precoUnitario(prod.getPreco()).build()
        ));

        when(pedidoRepositorio.findById(99L)).thenReturn(Optional.of(pedido));

        var dto = pedidoServico.buscarPorId(99L);
        assertEquals(99L, dto.getId());
        assertEquals(1, dto.getItens().size());
        assertEquals("Item", dto.getItens().get(0).getNomeProduto());
    }
}