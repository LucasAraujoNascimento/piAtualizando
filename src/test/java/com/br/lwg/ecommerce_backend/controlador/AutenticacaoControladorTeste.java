package com.br.lwg.ecommerce_backend.controlador;

import com.br.lwg.ecommerce_backend.dto.autenticacao.LoginRequisicaoDTO;
import com.br.lwg.ecommerce_backend.dto.autenticacao.RegistroRequisicaoDTO;
import com.br.lwg.ecommerce_backend.entidade.Papel;
import com.br.lwg.ecommerce_backend.entidade.Usuario;
import com.br.lwg.ecommerce_backend.repositorio.UsuarioRepositorio;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class AutenticacaoControladorTeste {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void limpa() {
        usuarioRepositorio.deleteAll();
    }

    @Test
    void registrarDeveRetornarToken() throws Exception {
        RegistroRequisicaoDTO dto = new RegistroRequisicaoDTO();
        dto.setNome("Novo");
        dto.setEmail("novo@ex.com");
        dto.setSenha("segredo123");

        mockMvc.perform(post("/api/autenticacao/registrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.papel").value("ROLE_USER"));
    }

    @Test
    void loginComCredenciaisValidas() throws Exception {
        Usuario u = Usuario.builder()
                .nome("Admin")
                .email("admin@ex.com")
                .senha(passwordEncoder.encode("admin123"))
                .papel(Papel.ADMIN)
                .habilitado(true)
                .build();
        usuarioRepositorio.save(u);

        LoginRequisicaoDTO dto = new LoginRequisicaoDTO();
        dto.setEmail("admin@ex.com");
        dto.setSenha("admin123");

        mockMvc.perform(post("/api/autenticacao/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").exists())
                .andExpect(jsonPath("$.papel").value("ROLE_ADMIN"));
    }

    @Test
    void loginCredenciaisInvalidasRetorna400() throws Exception {
        LoginRequisicaoDTO dto = new LoginRequisicaoDTO();
        dto.setEmail("inexistente@ex.com");
        dto.setSenha("qualquer");

        mockMvc.perform(post("/api/autenticacao/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string(containsString("Credenciais inválidas")));
    }
}