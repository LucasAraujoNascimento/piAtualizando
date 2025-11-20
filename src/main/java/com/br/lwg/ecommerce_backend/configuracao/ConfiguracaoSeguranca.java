package com.br.lwg.ecommerce_backend.configuracao;

import com.br.lwg.ecommerce_backend.repositorio.UsuarioRepositorio;
import com.br.lwg.ecommerce_backend.seguranca.FiltroJwtAutenticacao;
import com.br.lwg.ecommerce_backend.seguranca.JwtUtilitario;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;

import java.util.List;

/**
 * Classe de configuração de segurança:
 *  - Define regras de autorização.
 *  - Registra filtro JWT.
 *  - Configura CORS.
 *  - Expõe beans para PasswordEncoder e AuthenticationManager.
 */
@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class ConfiguracaoSeguranca {

    private final JwtUtilitario jwtUtilitario;
    private final UsuarioRepositorio usuarioRepositorio;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Desabilita CSRF para API stateless com JWT
                .csrf(csrf -> csrf.disable())
                // Configura CORS
                .cors(cors -> cors.configurationSource(request -> {
                    CorsConfiguration c = new CorsConfiguration();
                    // Ajuste estas origens para o endereço real do seu front
                    c.setAllowedOrigins(List.of(
                            "http://localhost:3000",
                            "http://127.0.0.1:5500",
                            "http://localhost:5173" // exemplo Vite
                    ));
                    c.setAllowedMethods(List.of("GET","POST","PUT","DELETE","OPTIONS"));
                    c.setAllowedHeaders(List.of("*"));
                    c.setAllowCredentials(true);
                    return c;
                }))
                // Regras de autorização
                .authorizeHttpRequests(auth -> auth
                        // Endpoints públicos
                        .requestMatchers("/api/autenticacao/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/produtos/**").permitAll()
                        // Qualquer outra requisição precisa estar autenticada
                        .anyRequest().authenticated()
                )
                // Adiciona filtro JWT antes do filtro padrão de autenticação de usuário e senha
                .addFilterBefore(new FiltroJwtAutenticacao(jwtUtilitario, usuarioRepositorio),
                        UsernamePasswordAuthenticationFilter.class)
                // httpBasic habilitado apenas para facilitar testes (pode remover depois)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt para armazenar senhas
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        // Necessário se futuramente for usar AuthenticationManager diretamente
        return configuration.getAuthenticationManager();
    }
}