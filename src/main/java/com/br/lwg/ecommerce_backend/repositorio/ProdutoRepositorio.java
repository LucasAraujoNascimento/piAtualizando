package com.br.lwg.ecommerce_backend.repositorio;

import com.br.lwg.ecommerce_backend.entidade.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepositorio extends JpaRepository<Produto, Long> {

    // Lista somente produtos ativos
    List<Produto> findByAtivoTrue();

    // Busca por nome contendo (ignora maiúsculas/minúsculas)
    List<Produto> findByNomeContainingIgnoreCase(String termo);
}