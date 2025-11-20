package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.dto.autenticacao.AutenticacaoRespostaDTO;
import com.br.lwg.ecommerce_backend.dto.autenticacao.LoginRequisicaoDTO;
import com.br.lwg.ecommerce_backend.dto.autenticacao.RegistroRequisicaoDTO;
import com.br.lwg.ecommerce_backend.entidade.Papel;
import com.br.lwg.ecommerce_backend.entidade.Usuario;
import com.br.lwg.ecommerce_backend.excecao.RequisicaoInvalidaException;
import com.br.lwg.ecommerce_backend.repositorio.UsuarioRepositorio;
import com.br.lwg.ecommerce_backend.seguranca.JwtUtilitario;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Serviço de autenticação - registro e login.
 */
@Service
@RequiredArgsConstructor
public class AutenticacaoServico {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtilitario jwtUtilitario;

    public AutenticacaoRespostaDTO registrar(RegistroRequisicaoDTO dto) {
        if (usuarioRepositorio.existsByEmail(dto.getEmail())) {
            throw new RequisicaoInvalidaException("Email já registrado");
        }

        Usuario usuario = Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .senha(passwordEncoder.encode(dto.getSenha()))
                .papel(Papel.USER)        // sempre USER no registro normal
                .habilitado(true)
                .build();

        usuarioRepositorio.save(usuario);

        String token = jwtUtilitario.gerarToken(usuario.getEmail(), usuario.getPapel().name());

        return AutenticacaoRespostaDTO.builder()
                .token(token)
                .papel("ROLE_" + usuario.getPapel().name())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .expiraEm(jwtUtilitario.getExpiracaoMillis())
                .build();
    }

    public AutenticacaoRespostaDTO login(LoginRequisicaoDTO dto) {
        Usuario usuario = usuarioRepositorio.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RequisicaoInvalidaException("Credenciais inválidas"));

        if (!usuario.getHabilitado()) {
            throw new RequisicaoInvalidaException("Usuário desabilitado");
        }

        if (!passwordEncoder.matches(dto.getSenha(), usuario.getSenha())) {
            throw new RequisicaoInvalidaException("Credenciais inválidas");
        }

        String token = jwtUtilitario.gerarToken(usuario.getEmail(), usuario.getPapel().name());

        return AutenticacaoRespostaDTO.builder()
                .token(token)
                .papel("ROLE_" + usuario.getPapel().name())
                .nome(usuario.getNome())
                .email(usuario.getEmail())
                .expiraEm(jwtUtilitario.getExpiracaoMillis())
                .build();
    }
}