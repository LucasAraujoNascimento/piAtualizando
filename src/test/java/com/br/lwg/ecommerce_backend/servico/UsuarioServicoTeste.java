package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.dto.usuario.UsuarioCriarDTO;
import com.br.lwg.ecommerce_backend.entidade.Papel;
import com.br.lwg.ecommerce_backend.entidade.Usuario;
import com.br.lwg.ecommerce_backend.excecao.RecursoNaoEncontradoException;
import com.br.lwg.ecommerce_backend.excecao.RequisicaoInvalidaException;
import com.br.lwg.ecommerce_backend.repositorio.UsuarioRepositorio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UsuarioServicoTeste {

    private UsuarioRepositorio usuarioRepositorio;
    private PasswordEncoder passwordEncoder;
    private UsuarioServico usuarioServico;

    @BeforeEach
    void setUp() {
        usuarioRepositorio = mock(UsuarioRepositorio.class);
        passwordEncoder = mock(PasswordEncoder.class);
        usuarioServico = new UsuarioServico(usuarioRepositorio, passwordEncoder);
    }

    @Test
    void criarUsuarioSucesso() {
        UsuarioCriarDTO dto = new UsuarioCriarDTO();
        dto.setNome("Fulano");
        dto.setEmail("fulano@exemplo.com");
        dto.setSenha("senha123");
        dto.setPapel("ADMIN");

        when(usuarioRepositorio.existsByEmail(dto.getEmail())).thenReturn(false);
        when(passwordEncoder.encode("senha123")).thenReturn("HASH");

        var criado = usuarioServico.criar(dto);

        assertEquals("Fulano", criado.getNome());
        assertEquals("fulano@exemplo.com", criado.getEmail());
        assertEquals("ROLE_ADMIN", criado.getPapel());

        ArgumentCaptor<Usuario> captor = ArgumentCaptor.forClass(Usuario.class);
        verify(usuarioRepositorio).save(captor.capture());
        assertEquals(Papel.ADMIN, captor.getValue().getPapel());
        assertEquals("HASH", captor.getValue().getSenha());
    }

    @Test
    void criarUsuarioEmailDuplicadoLancaExcecao() {
        UsuarioCriarDTO dto = new UsuarioCriarDTO();
        dto.setNome("Teste");
        dto.setEmail("dup@exemplo.com");
        dto.setSenha("senha123");
        dto.setPapel("USER");

        when(usuarioRepositorio.existsByEmail(dto.getEmail())).thenReturn(true);

        assertThrows(RequisicaoInvalidaException.class, () -> usuarioServico.criar(dto));
    }

    @Test
    void buscarUsuarioNaoExistenteLanca404() {
        when(usuarioRepositorio.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RecursoNaoEncontradoException.class, () -> usuarioServico.buscarPorId(99L));
    }

    @Test
    void atualizarUsuarioSucesso() {
        UsuarioCriarDTO dto = new UsuarioCriarDTO();
        dto.setNome("Novo");
        dto.setEmail("novo@exemplo.com");
        dto.setSenha("novaSenha");
        dto.setPapel("USER");

        Usuario existente = Usuario.builder()
                .id(1L)
                .nome("Antigo")
                .email("antigo@exemplo.com")
                .senha("HASH_OLD")
                .papel(Papel.ADMIN)
                .habilitado(true)
                .build();

        when(usuarioRepositorio.findById(1L)).thenReturn(Optional.of(existente));
        when(usuarioRepositorio.existsByEmail("novo@exemplo.com")).thenReturn(false);
        when(passwordEncoder.encode("novaSenha")).thenReturn("HASH_NEW");

        var atualizado = usuarioServico.atualizar(1L, dto);

        assertEquals("Novo", atualizado.getNome());
        assertEquals("novo@exemplo.com", atualizado.getEmail());
        assertEquals("ROLE_USER", atualizado.getPapel());
        verify(usuarioRepositorio).save(existente);
        assertEquals("HASH_NEW", existente.getSenha());
    }
}