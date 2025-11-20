package com.br.lwg.ecommerce_backend.controlador;

import com.br.lwg.ecommerce_backend.dto.pedido.PedidoDTO;
import com.br.lwg.ecommerce_backend.servico.PedidoServico;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

/**
 * Consulta de pedidos (simples) para usuário autenticado.
 */
@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
public class PedidoControlador {

    private final PedidoServico pedidoServico;

    @GetMapping("/{id}")
    public PedidoDTO obter(@PathVariable Long id) {
        return pedidoServico.buscarPorId(id);
    }
}