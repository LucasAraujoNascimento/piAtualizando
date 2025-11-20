package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.dto.produto.ProdutoCriarDTO;
import com.br.lwg.ecommerce_backend.dto.produto.ProdutoDTO;
import com.br.lwg.ecommerce_backend.entidade.Produto;
import com.br.lwg.ecommerce_backend.excecao.RecursoNaoEncontradoException;
import com.br.lwg.ecommerce_backend.repositorio.ProdutoRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Serviço de produtos (CRUD).
 */
@Service
@RequiredArgsConstructor
public class ProdutoServico {

    private final ProdutoRepositorio produtoRepositorio;

    public List<ProdutoDTO> listar() {
        // Poderia usar findByAtivoTrue() se quiser apenas ativos
        return produtoRepositorio.findAll().stream()
                .map(this::paraDTO)
                .toList();
    }

    public ProdutoDTO obter(Long id) {
        Produto p = produtoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado"));
        return paraDTO(p);
    }

    public ProdutoDTO criar(ProdutoCriarDTO dto) {
        Produto p = Produto.builder()
                .nome(dto.getNome())
                .descricao(dto.getDescricao())
                .preco(dto.getPreco())
                .estoque(dto.getEstoque())
                .urlImagem(dto.getUrlImagem())
                .ativo(true)
                .build();
        produtoRepositorio.save(p);
        return paraDTO(p);
    }

    public ProdutoDTO atualizar(Long id, ProdutoCriarDTO dto) {
        Produto p = produtoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado"));
        p.setNome(dto.getNome());
        p.setDescricao(dto.getDescricao());
        p.setPreco(dto.getPreco());
        p.setEstoque(dto.getEstoque());
        p.setUrlImagem(dto.getUrlImagem());
        produtoRepositorio.save(p);
        return paraDTO(p);
    }

    public void remover(Long id) {
        Produto p = produtoRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado"));
        produtoRepositorio.delete(p);
    }

    private ProdutoDTO paraDTO(Produto p) {
        return ProdutoDTO.builder()
                .id(p.getId())
                .nome(p.getNome())
                .descricao(p.getDescricao())
                .preco(p.getPreco())
                .estoque(p.getEstoque())
                .urlImagem(p.getUrlImagem())
                .ativo(p.getAtivo())
                .build();
    }
}