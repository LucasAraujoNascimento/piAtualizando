package com.br.lwg.ecommerce_backend.seguranca;

import com.br.lwg.ecommerce_backend.entidade.Usuario;
import com.br.lwg.ecommerce_backend.repositorio.UsuarioRepositorio;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Filtro que valida o token JWT em cada requisição.
 * Se válido, popula o SecurityContext com o email e papel.
 */
@RequiredArgsConstructor
public class FiltroJwtAutenticacao extends OncePerRequestFilter {

    private final JwtUtilitario jwtUtilitario;
    private final UsuarioRepositorio usuarioRepositorio;

    public FiltroJwtAutenticacao(JwtUtilitario jwtUtilitario, UsuarioRepositorio usuarioRepositorio) {
        this.jwtUtilitario = jwtUtilitario;
        this.usuarioRepositorio = usuarioRepositorio;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest requisicao,
                                    HttpServletResponse resposta,
                                    FilterChain cadeia) throws ServletException, IOException {

        String cabecalho = requisicao.getHeader(HttpHeaders.AUTHORIZATION);

        if (StringUtils.hasText(cabecalho) && cabecalho.startsWith("Bearer ")) {
            String token = cabecalho.substring(7);
            try {
                // Valida token (parse lança exceção se inválido)
                String email = jwtUtilitario.obterEmail(token);
                Optional<Usuario> usuarioOpt = usuarioRepositorio.findByEmail(email);

                if (usuarioOpt.isPresent()) {
                    Usuario usuario = usuarioOpt.get();
                    // Monta autoridade ROLE_<PAPEL>
                    SimpleGrantedAuthority autoridade =
                            new SimpleGrantedAuthority("ROLE_" + usuario.getPapel().name());

                    UsernamePasswordAuthenticationToken autenticacao =
                            new UsernamePasswordAuthenticationToken(
                                    email, // principal (poderia ser objeto usuário)
                                    null,  // credenciais não são armazenadas aqui
                                    List.of(autoridade)
                            );
                    SecurityContextHolder.getContext().setAuthentication(autenticacao);
                }
            } catch (JwtException | IllegalArgumentException e) {
                // Token inválido ou parse falhou. Opcionalmente poderíamos enviar 401 aqui:
                // resposta.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                // return;
                // Mas optamos por seguir sem autenticação (permitindo endpoints públicos).
            }
        }

        cadeia.doFilter(requisicao, resposta);
    }
}