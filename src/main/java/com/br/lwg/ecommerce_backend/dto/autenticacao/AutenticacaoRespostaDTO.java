package com.br.lwg.ecommerce_backend.dto.autenticacao;

import lombok.Builder;
import lombok.Data;

/**
 * DTO de resposta após login ou registro.
 */
@Data
@Builder
public class AutenticacaoRespostaDTO {
    private String token;
    private String papel;      // ROLE_ADMIN ou ROLE_USER
    private String nome;
    private String email;
    private long expiraEm;     // milissegundos até expirar
}