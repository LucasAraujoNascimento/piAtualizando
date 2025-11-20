package com.br.lwg.ecommerce_backend.dto.produto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.math.BigDecimal;

/**
 * DTO de entrada para criação/atualização de produto.
 */
@Data
public class ProdutoCriarDTO {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 140, message = "Nome deve ter entre 2 e 140 caracteres")
    private String nome;

    @NotBlank(message = "Descrição é obrigatória")
    @Size(min = 5, max = 600, message = "Descrição deve ter entre 5 e 600 caracteres")
    private String descricao;

    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "Preço deve ser positivo")
    private BigDecimal preco;

    @NotNull(message = "Estoque é obrigatório")
    @Positive(message = "Estoque deve ser positivo")
    private Integer estoque;

    @Size(max = 500, message = "URL da imagem deve ter no máximo 500 caracteres")
    private String urlImagem;
}