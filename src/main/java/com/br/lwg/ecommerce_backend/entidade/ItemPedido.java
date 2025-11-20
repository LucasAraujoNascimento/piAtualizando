package com.br.lwg.ecommerce_backend.entidade;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * Item do pedido (snapshot do produto no momento da compra).
 */
@Entity
@Table(name = "item_pedido")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ItemPedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Pedido ao qual pertence
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "pedido_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_itempedido_pedido"))
    @ToString.Exclude
    private Pedido pedido;

    // Produto referenciado (snapshot de preço será guardado em precoUnitario)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_itempedido_produto"))
    @ToString.Exclude
    private Produto produto;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precoUnitario;
}