package com.br.lwg.ecommerce_backend.dto.carrinho;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO de saída do carrinho completo do usuário.
 */
@Data
@Builder
public class CarrinhoDTO {
    private Long id;
    private Long usuarioId;
    private List<ItemCarrinhoDTO> itens;
    private BigDecimal total; // soma dos totais dos itens
}