package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.dto.carrinho.CarrinhoDTO;
import com.br.lwg.ecommerce_backend.dto.carrinho.ItemCarrinhoDTO;
import com.br.lwg.ecommerce_backend.entidade.*;
import com.br.lwg.ecommerce_backend.excecao.RequisicaoInvalidaException;
import com.br.lwg.ecommerce_backend.excecao.RecursoNaoEncontradoException;
import com.br.lwg.ecommerce_backend.repositorio.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Serviço de gestão do carrinho.
 */
@Service
@RequiredArgsConstructor
public class CarrinhoServico {

    private final UsuarioRepositorio usuarioRepositorio;
    private final CarrinhoRepositorio carrinhoRepositorio;
    private final ItemCarrinhoRepositorio itemCarrinhoRepositorio;
    private final ProdutoRepositorio produtoRepositorio;
    private final PedidoRepositorio pedidoRepositorio;
    private final ItemPedidoRepositorio itemPedidoRepositorio;

    public CarrinhoDTO obterCarrinho(String email) {
        Usuario usuario = usuarioRepositorio.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        Carrinho carrinho = carrinhoRepositorio.findByUsuario(usuario)
                .orElseGet(() -> carrinhoRepositorio.save(Carrinho.builder().usuario(usuario).build()));

        return paraDTO(carrinho);
    }

    public CarrinhoDTO adicionarItem(String email, Long produtoId, Integer quantidade) {
        if (quantidade == null || quantidade <= 0)
            throw new RequisicaoInvalidaException("Quantidade inválida");

        Usuario usuario = usuarioRepositorio.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        Produto produto = produtoRepositorio.findById(produtoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado"));

        Carrinho carrinho = carrinhoRepositorio.findByUsuario(usuario)
                .orElseGet(() -> carrinhoRepositorio.save(Carrinho.builder().usuario(usuario).build()));

        ItemCarrinho itemExistente = carrinho.getItens().stream()
                .filter(i -> i.getProduto().getId().equals(produtoId))
                .findFirst()
                .orElse(null);

        if (itemExistente == null) {
            ItemCarrinho novo = ItemCarrinho.builder()
                    .carrinho(carrinho)
                    .produto(produto)
                    .quantidade(quantidade)
                    .build();
            carrinho.getItens().add(novo);
        } else {
            itemExistente.setQuantidade(itemExistente.getQuantidade() + quantidade);
        }

        carrinhoRepositorio.save(carrinho);
        return paraDTO(carrinho);
    }

    public CarrinhoDTO atualizarItem(String email, Long itemId, Integer quantidade) {
        if (quantidade == null || quantidade <= 0)
            throw new RequisicaoInvalidaException("Quantidade inválida");

        Usuario usuario = usuarioRepositorio.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        Carrinho carrinho = carrinhoRepositorio.findByUsuario(usuario)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Carrinho não encontrado"));

        ItemCarrinho item = carrinho.getItens().stream()
                .filter(i -> i.getId().equals(itemId))
                .findFirst()
                .orElseThrow(() -> new RecursoNaoEncontradoException("Item não encontrado"));

        item.setQuantidade(quantidade);
        carrinhoRepositorio.save(carrinho);
        return paraDTO(carrinho);
    }

    public CarrinhoDTO removerItem(String email, Long itemId) {
        Usuario usuario = usuarioRepositorio.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        Carrinho carrinho = carrinhoRepositorio.findByUsuario(usuario)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Carrinho não encontrado"));

        carrinho.getItens().removeIf(i -> i.getId().equals(itemId));
        carrinhoRepositorio.save(carrinho);

        return paraDTO(carrinho);
    }

    public Long finalizar(String email) {
        Usuario usuario = usuarioRepositorio.findByEmail(email)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        Carrinho carrinho = carrinhoRepositorio.findByUsuario(usuario)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Carrinho não encontrado"));

        if (carrinho.getItens().isEmpty()) {
            throw new RequisicaoInvalidaException("Carrinho vazio");
        }

        Pedido pedido = Pedido.builder()
                .usuario(usuario)
                .status("CRIADO")
                .build();
        pedidoRepositorio.save(pedido);

        // Converte cada item do carrinho para ItemPedido
        for (ItemCarrinho ic : carrinho.getItens()) {
            ItemPedido ip = ItemPedido.builder()
                    .pedido(pedido)
                    .produto(ic.getProduto())
                    .quantidade(ic.getQuantidade())
                    .precoUnitario(ic.getProduto().getPreco())
                    .build();
            pedido.getItens().add(ip);
            itemPedidoRepositorio.save(ip);
        }

        // Limpa carrinho
        carrinho.getItens().clear();
        carrinhoRepositorio.save(carrinho);

        return pedido.getId();
    }

    private CarrinhoDTO paraDTO(Carrinho carrinho) {
        List<ItemCarrinhoDTO> itens = carrinho.getItens().stream()
                .map(ic -> {
                    var unit = ic.getProduto().getPreco();
                    var total = unit.multiply(BigDecimal.valueOf(ic.getQuantidade()));
                    return ItemCarrinhoDTO.builder()
                            .id(ic.getId())
                            .produtoId(ic.getProduto().getId())
                            .nomeProduto(ic.getProduto().getNome())
                            .quantidade(ic.getQuantidade())
                            .precoUnitario(unit)
                            .total(total)
                            .build();
                }).toList();

        BigDecimal totalCarrinho = itens.stream()
                .map(ItemCarrinhoDTO::getTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return CarrinhoDTO.builder()
                .id(carrinho.getId())
                .usuarioId(carrinho.getUsuario().getId())
                .itens(itens)
                .total(totalCarrinho)
                .build();
    }
}