-- ============================================
-- SCRIPT DE CRIAÇÃO DO BANCO DE DADOS
-- Projeto: Cadastro de Alunos - SENAI
-- ============================================

-- Conectar ao MySQL
-- mysql -u root -p

-- Criar o banco de dados
CREATE DATABASE senai_alunos
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

-- Verificar a criação
SHOW DATABASES;

-- (Opcional) Criar usuário específico
CREATE USER 'senai_app'@'localhost' IDENTIFIED BY 'SenaiApp@2026';
GRANT ALL PRIVILEGES ON senai_alunos.* TO 'senai_app'@'localhost';
FLUSH PRIVILEGES;

-- ============================================
-- NOTA: A tabela "alunos" será criada
-- automaticamente pelo Hibernate quando a
-- aplicação for iniciada, pois o ddl-auto
-- está configurado como "update" no
-- application.properties.
-- ============================================
