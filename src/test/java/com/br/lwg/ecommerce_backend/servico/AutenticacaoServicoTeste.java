package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.dto.autenticacao.LoginRequisicaoDTO;
import com.br.lwg.ecommerce_backend.dto.autenticacao.RegistroRequisicaoDTO;
import com.br.lwg.ecommerce_backend.entidade.Papel;
import com.br.lwg.ecommerce_backend.entidade.Usuario;
import com.br.lwg.ecommerce_backend.excecao.RequisicaoInvalidaException;
import com.br.lwg.ecommerce_backend.repositorio.UsuarioRepositorio;
import com.br.lwg.ecommerce_backend.seguranca.JwtUtilitario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AutenticacaoServicoTeste {

    private UsuarioRepositorio usuarioRepositorio;
    private PasswordEncoder passwordEncoder;
    private JwtUtilitario jwtUtilitario;
    private AutenticacaoServico autenticacaoServico;

    @BeforeEach
    void setUp() {
        usuarioRepositorio = mock(UsuarioRepositorio.class);
        passwordEncoder = mock(PasswordEncoder.class);
        jwtUtilitario = mock(JwtUtilitario.class);
        autenticacaoServico = new AutenticacaoServico(usuarioRepositorio, passwordEncoder, jwtUtilitario);
    }

    @Test
    void registrarSucesso() {
        RegistroRequisicaoDTO dto = new RegistroRequisicaoDTO();
        dto.setNome("Fulano");
        dto.setEmail("fulano@exemplo.com");
        dto.setSenha("senha123");

        when(usuarioRepositorio.existsByEmail("fulano@exemplo.com")).thenReturn(false);
        when(passwordEncoder.encode("senha123")).thenReturn("HASH");
        when(jwtUtilitario.gerarToken("fulano@exemplo.com", "USER")).thenReturn("TOKEN");
        when(jwtUtilitario.getExpiracaoMillis()).thenReturn(3600000L);

        var resp = autenticacaoServico.registrar(dto);
        assertEquals("Fulano", resp.getNome());
        assertEquals("ROLE_USER", resp.getPapel());
        assertEquals("TOKEN", resp.getToken());
    }

    @Test
    void registrarEmailDuplicado() {
        RegistroRequisicaoDTO dto = new RegistroRequisicaoDTO();
        dto.setNome("F");
        dto.setEmail("dup@exemplo.com");
        dto.setSenha("senha123");

        when(usuarioRepositorio.existsByEmail("dup@exemplo.com")).thenReturn(true);

        assertThrows(RequisicaoInvalidaException.class, () -> autenticacaoServico.registrar(dto));
    }

    @Test
    void loginSucesso() {
        LoginRequisicaoDTO dto = new LoginRequisicaoDTO();
        dto.setEmail("a@b.com");
        dto.setSenha("segredo");

        Usuario u = Usuario.builder()
                .id(1L)
                .nome("Teste")
                .email("a@b.com")
                .senha("HASH")
                .papel(Papel.ADMIN)
                .habilitado(true)
                .build();

        when(usuarioRepositorio.findByEmail("a@b.com")).thenReturn(Optional.of(u));
        when(passwordEncoder.matches("segredo", "HASH")).thenReturn(true);
        when(jwtUtilitario.gerarToken("a@b.com", "ADMIN")).thenReturn("TOK_ADMIN");
        when(jwtUtilitario.getExpiracaoMillis()).thenReturn(3600000L);

        var resp = autenticacaoServico.login(dto);
        assertEquals("TOK_ADMIN", resp.getToken());
        assertEquals("ROLE_ADMIN", resp.getPapel());
    }

    @Test
    void loginCredenciaisInvalidas() {
        LoginRequisicaoDTO dto = new LoginRequisicaoDTO();
        dto.setEmail("x@x.com");
        dto.setSenha("errada");

        when(usuarioRepositorio.findByEmail("x@x.com")).thenReturn(Optional.empty());

        assertThrows(RequisicaoInvalidaException.class, () -> autenticacaoServico.login(dto));
    }
}