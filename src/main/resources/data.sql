-- Script de inicialização do banco de dados

-- Inserção de usuários ficticios
-- Senha: admin123 (criptografada com BCrypt)
INSERT IGNORE INTO usuario (username, password, role) VALUES 
('admin', '$2a$10$N.zmdr9k7uOCQb376NoUnuTrukrnKrERdQk8AiXKMQ6btf8K0pjt6', 'ADMIN'),
('usuario', '$2a$10$N.zmdr9k7uOCQb376NoUnuTrukrnKrERdQk8AiXKMQ6btf8K0pjt6', 'USER');
SELECT id, username, role FROM usuario;

SELECT 'Clientes inseridos:' as info;
SELECT id, nome, email, cpf, status FROM cliente;