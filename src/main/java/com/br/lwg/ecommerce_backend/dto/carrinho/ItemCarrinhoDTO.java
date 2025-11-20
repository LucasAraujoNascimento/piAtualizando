package com.br.lwg.ecommerce_backend.dto.carrinho;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * Representa um item dentro do carrinho na resposta.
 */
@Data
@Builder
public class ItemCarrinhoDTO {
    private Long id;
    private Long produtoId;
    private String nomeProduto;
    private Integer quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal total; // precoUnitario * quantidade
}