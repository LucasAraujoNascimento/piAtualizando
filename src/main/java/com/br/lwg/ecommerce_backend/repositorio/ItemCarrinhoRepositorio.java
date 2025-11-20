package com.br.lwg.ecommerce_backend.repositorio;

import com.br.lwg.ecommerce_backend.entidade.ItemCarrinho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemCarrinhoRepositorio extends JpaRepository<ItemCarrinho, Long> {
    // Métodos adicionais podem ser adicionados conforme necessidade
}