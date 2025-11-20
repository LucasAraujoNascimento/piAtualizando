package com.br.lwg.ecommerce_backend.dto.pedido;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.List;

/**
 * DTO de saída para um pedido completo.
 */
@Data
@Builder
public class PedidoDTO {
    private Long id;
    private Long usuarioId;
    private String status;
    private Instant criadoEm;
    private List<ItemPedidoDTO> itens;
}