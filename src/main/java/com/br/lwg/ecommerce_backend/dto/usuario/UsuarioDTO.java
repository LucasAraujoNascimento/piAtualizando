package com.br.lwg.ecommerce_backend.dto.usuario;

import lombok.Builder;
import lombok.Data;

import java.time.Instant;

/**
 * DTO de saída para usuário.
 */
@Data
@Builder
public class UsuarioDTO {
    private Long id;
    private String nome;
    private String email;
    private String papel;       // ROLE_ADMIN ou ROLE_USER
    private Boolean habilitado;
    private Instant criadoEm;
    private Instant atualizadoEm;
}