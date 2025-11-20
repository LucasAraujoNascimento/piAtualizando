package com.br.lwg.ecommerce_backend.servico;

import com.br.lwg.ecommerce_backend.dto.usuario.UsuarioCriarDTO;
import com.br.lwg.ecommerce_backend.dto.usuario.UsuarioDTO;
import com.br.lwg.ecommerce_backend.entidade.Papel;
import com.br.lwg.ecommerce_backend.entidade.Usuario;
import com.br.lwg.ecommerce_backend.excecao.RequisicaoInvalidaException;
import com.br.lwg.ecommerce_backend.excecao.RecursoNaoEncontradoException;
import com.br.lwg.ecommerce_backend.repositorio.UsuarioRepositorio;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Serviço de operações de usuário (ADMIN).
 */
@Service
@RequiredArgsConstructor
public class UsuarioServico {

    private final UsuarioRepositorio usuarioRepositorio;
    private final PasswordEncoder passwordEncoder;

    public List<UsuarioDTO> listarTodos() {
        return usuarioRepositorio.findAll().stream()
                .map(this::paraDTO)
                .toList();
    }

    public UsuarioDTO buscarPorId(Long id) {
        Usuario usuario = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
        return paraDTO(usuario);
    }

    public UsuarioDTO criar(UsuarioCriarDTO dto) {
        if (usuarioRepositorio.existsByEmail(dto.getEmail())) {
            throw new RequisicaoInvalidaException("Email já existe");
        }
        Papel papel;
        try {
            papel = Papel.valueOf(dto.getPapel());
        } catch (IllegalArgumentException ex) {
            throw new RequisicaoInvalidaException("Papel inválido (use ADMIN ou USER)");
        }

        Usuario usuario = Usuario.builder()
                .nome(dto.getNome())
                .email(dto.getEmail())
                .senha(passwordEncoder.encode(dto.getSenha()))
                .papel(papel)
                .habilitado(true)
                .build();

        usuarioRepositorio.save(usuario);
        return paraDTO(usuario);
    }

    public UsuarioDTO atualizar(Long id, UsuarioCriarDTO dto) {
        Usuario usuario = usuarioRepositorio.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));

        if (!usuario.getEmail().equals(dto.getEmail()) &&
                usuarioRepositorio.existsByEmail(dto.getEmail())) {
            throw new RequisicaoInvalidaException("Email já utilizado por outro usuário");
        }

        usuario.setNome(dto.getNome());
        usuario.setEmail(dto.getEmail());

        try {
            usuario.setPapel(Papel.valueOf(dto.getPapel()));
        } catch (IllegalArgumentException ex) {
            throw new RequisicaoInvalidaException("Papel inválido (use ADMIN ou USER)");
        }

        if (dto.getSenha() != null && !dto.getSenha().isBlank()) {
            usuario.setSenha(passwordEncoder.encode(dto.getSenha()));
        }

        usuarioRepositorio.save(usuario);
        return paraDTO(usuario);
    }

    public void remover(Long id) {
        if (!usuarioRepositorio.existsById(id)) {
            throw new RecursoNaoEncontradoException("Usuário não encontrado");
        }
        usuarioRepositorio.deleteById(id);
    }

    private UsuarioDTO paraDTO(Usuario u) {
        return UsuarioDTO.builder()
                .id(u.getId())
                .nome(u.getNome())
                .email(u.getEmail())
                .papel("ROLE_" + u.getPapel().name())
                .habilitado(u.getHabilitado())
                .criadoEm(u.getCriadoEm())
                .atualizadoEm(u.getAtualizadoEm())
                .build();
    }
}