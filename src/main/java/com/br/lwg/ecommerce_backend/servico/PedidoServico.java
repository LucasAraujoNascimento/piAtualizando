package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.dto.pedido.ItemPedidoDTO;
import com.br.lwg.ecommerce_backend.dto.pedido.PedidoDTO;
import com.br.lwg.ecommerce_backend.entidade.Pedido;
import com.br.lwg.ecommerce_backend.excecao.RecursoNaoEncontradoException;
import com.br.lwg.ecommerce_backend.repositorio.PedidoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Serviço de pedidos (consulta simples).
 */
@Service
@RequiredArgsConstructor
public class PedidoServico {

    private final PedidoRepositorio pedidoRepositorio;

    public PedidoDTO buscarPorId(Long id) {
        Pedido p = pedidoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Pedido não encontrado"));

        return PedidoDTO.builder()
                .id(p.getId())
                .usuarioId(p.getUsuario().getId())
                .status(p.getStatus())
                .criadoEm(p.getCriadoEm())
                .itens(p.getItens().stream()
                        .map(i -> ItemPedidoDTO.builder()
                                .id(i.getId())
                                .produtoId(i.getProduto().getId())
                                .nomeProduto(i.getProduto().getNome())
                                .quantidade(i.getQuantidade())
                                .precoUnitario(i.getPrecoUnitario())
                                .build()
                        ).toList())
                .build();
    }
}