package com.br.lwg.ecommerce_backend.repositorio;

import com.br.lwg.ecommerce_backend.entidade.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepositorio extends JpaRepository<Pedido, Long> {

    // Lista pedidos de um usuário (mais recente primeiro)
    List<Pedido> findByUsuarioIdOrderByIdDesc(Long usuarioId);
}