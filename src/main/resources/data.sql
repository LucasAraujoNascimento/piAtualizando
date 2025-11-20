-- Seed inicial: cria usuário administrador.
-- A senha 'admin123' já está codificada em BCrypt no hash abaixo.
-- Caso queira trocar a senha, gere um novo hash BCrypt.

INSERT INTO usuario (nome, email, senha, papel, habilitado, criado_em, atualizado_em)
VALUES (
    'Administrador',
    'admin@site.com',
    '$2a$10$Z1h6BsScjVQ1Ziob6dZv3e8AdHgCprlrRkzCWcxNAQ/6M3.Ht0jGu',  -- admin123
    'ADMIN',
    TRUE,
    CURRENT_TIMESTAMP,
    CURRENT_TIMESTAMP
);