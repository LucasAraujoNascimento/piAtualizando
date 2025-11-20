package com.br.lwg.ecommerce_backend.excecao;

/**
 * Exceção para erros de validação/regra de negócio inválida (400).
 */
public class RequisicaoInvalidaException extends RuntimeException {
    public RequisicaoInvalidaException(String mensagem) {
        super(mensagem);
    }
}