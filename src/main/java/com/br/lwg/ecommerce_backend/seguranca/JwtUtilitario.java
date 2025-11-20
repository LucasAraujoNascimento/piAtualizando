package com.br.lwg.ecommerce_backend.seguranca;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

/**
 * Utilitário para geração e validação de tokens JWT.
 * O token contém:
 *  - subject: email do usuário
 *  - claim "papel": ADMIN ou USER
 */
@Component
public class JwtUtilitario {

    @Value("${seguranca.jwt.segredo}")
    private String segredo;

    @Value("${seguranca.jwt.expiracao}")
    private Long expiracaoMillis;

    private Key obterChaveAssinatura() {
        // Usa HMAC-SHA com chave derivada da string (deve ter tamanho suficiente)
        return Keys.hmacShaKeyFor(segredo.getBytes());
    }

    /**
     * Gera um token com o email como subject e papel como claim.
     */
    public String gerarToken(String email, String papel) {
        Date agora = new Date();
        Date exp = new Date(agora.getTime() + expiracaoMillis);
        return Jwts.builder()
                .setSubject(email)
                .claim("papel", papel)
                .setIssuedAt(agora)
                .setExpiration(exp)
                .signWith(obterChaveAssinatura(), SignatureAlgorithm.HS256)
                .compact();
    }

    /**
     * Faz parse e valida assinatura + expiração.
     * Lança JwtException se inválido.
     */
    public Jws<Claims> parse(String token) throws JwtException {
        return Jwts.parserBuilder()
                .setSigningKey(obterChaveAssinatura())
                .build()
                .parseClaimsJws(token);
    }

    public String obterEmail(String token) {
        return parse(token).getBody().getSubject();
    }

    public String obterPapel(String token) {
        Object papel = parse(token).getBody().get("papel");
        return papel != null ? papel.toString() : null;
    }

    public boolean expirado(String token) {
        return parse(token).getBody().getExpiration().before(new Date());
    }

    public Long getExpiracaoMillis() {
        return expiracaoMillis;
    }
}