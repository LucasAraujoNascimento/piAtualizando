package com.br.lwg.ecommerce_backend.entidade;

import jakarta.persistence.*;
import lombok.*;

/**
 * Item dentro do carrinho de compras.
 */
@Entity
@Table(name = "item_carrinho")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class ItemCarrinho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Carrinho ao qual pertence
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "carrinho_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_itemcarrinho_carrinho"))
    @ToString.Exclude
    private Carrinho carrinho;

    // Produto referenciado
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "produto_id", nullable = false,
            foreignKey = @ForeignKey(name = "fk_itemcarrinho_produto"))
    @ToString.Exclude
    private Produto produto;

    @Column(nullable = false)
    private Integer quantidade;
}