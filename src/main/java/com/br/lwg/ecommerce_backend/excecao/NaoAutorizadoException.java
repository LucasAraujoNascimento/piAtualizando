package com.br.lwg.ecommerce_backend.excecao;

/**
 * Exceção para falha de autenticação/autorização (401 / 403).
 * Por simplicidade tratamos como 401 no handler.
 */
public class NaoAutorizadoException extends RuntimeException {
    public NaoAutorizadoException(String mensagem) {
        super(mensagem);
    }
}