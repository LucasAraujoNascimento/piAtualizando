package com.br.lwg.ecommerce_backend.dto.produto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * DTO de saída para exibição de produto.
 */
@Data
@Builder
public class ProdutoDTO {
    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private Integer estoque;
    private String urlImagem;
    private Boolean ativo;
}