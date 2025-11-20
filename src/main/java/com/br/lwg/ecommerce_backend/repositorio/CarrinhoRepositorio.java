package com.br.lwg.ecommerce_backend.repositorio;

import com.br.lwg.ecommerce_backend.entidade.Carrinho;
import com.br.lwg.ecommerce_backend.entidade.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CarrinhoRepositorio extends JpaRepository<Carrinho, Long> {

    Optional<Carrinho> findByUsuario(Usuario usuario);
}