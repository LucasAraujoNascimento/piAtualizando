package com.br.lwg.ecommerce_backend.dto.autenticacao;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO de entrada para registro de novo usuário.
 * O usuário sempre inicia com papel USER (definido no serviço).
 */
@Data
public class RegistroRequisicaoDTO {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, max = 120, message = "Nome deve ter entre 2 e 120 caracteres")
    private String nome;

    @Email(message = "Email inválido")
    @NotBlank(message = "Email é obrigatório")
    private String email;

    @NotBlank(message = "Senha é obrigatória")
    @Size(min = 6, max = 60, message = "Senha deve ter entre 6 e 60 caracteres")
    private String senha;
}