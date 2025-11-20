package com.br.lwg.ecommerce_backend.controlador;

import com.br.lwg.ecommerce_backend.dto.usuario.UsuarioCriarDTO;
import com.br.lwg.ecommerce_backend.dto.usuario.UsuarioDTO;
import com.br.lwg.ecommerce_backend.servico.UsuarioServico;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CRUD de usuários restrito a ADMIN.
 */
@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class UsuarioControlador {

    private final UsuarioServico usuarioServico;

    @GetMapping
    public List<UsuarioDTO> listar() {
        return usuarioServico.listarTodos();
    }

    @GetMapping("/{id}")
    public UsuarioDTO obter(@PathVariable Long id) {
        return usuarioServico.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioDTO criar(@Valid @RequestBody UsuarioCriarDTO dto) {
        return usuarioServico.criar(dto);
    }

    @PutMapping("/{id}")
    public UsuarioDTO atualizar(@PathVariable Long id, @Valid @RequestBody UsuarioCriarDTO dto) {
        return usuarioServico.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        usuarioServico.remover(id);
    }
}