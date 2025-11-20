package com.br.lwg.ecommerce_backend.dto.pedido;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * DTO que representa um item dentro de um pedido.
 */
@Data
@Builder
public class ItemPedidoDTO {
    private Long id;
    private Long produtoId;
    private String nomeProduto;
    private Integer quantidade;
    private BigDecimal precoUnitario;
}