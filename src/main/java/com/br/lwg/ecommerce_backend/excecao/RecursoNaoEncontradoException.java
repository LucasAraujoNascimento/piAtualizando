package com.br.lwg.ecommerce_backend.excecao;

/**
 * Exceção para recursos não encontrados (404).
 */
public class RecursoNaoEncontradoException extends RuntimeException {
    public RecursoNaoEncontradoException(String mensagem) {
        super(mensagem);
    }
}