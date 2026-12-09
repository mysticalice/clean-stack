CREATE DATABASE IF NOT EXISTS cleanstack CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE cleanstack; 

CREATE TABLE debts (
  id VARCHAR(50) PRIMARY KEY,
  title VARCHAR(150) NOT NULL,
  description TEXT NULL,
  `system` VARCHAR(100) NOT NULL,
  component VARCHAR(100) NULL,
  type VARCHAR(60) NOT NULL,
  assignee_name VARCHAR(100) NULL,
  assignee_role VARCHAR(100) NULL,
  status VARCHAR(30) NOT NULL DEFAULT 'A fazer',
  found_in VARCHAR(60) NULL,
  impact INT NOT NULL,
  risk INT NOT NULL,
  effort INT NOT NULL,
  score INT NOT NULL,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE debt_references (
  debt_id VARCHAR(50) NOT NULL,
  url VARCHAR(255) NOT NULL,
  CONSTRAINT fk_debt_references FOREIGN KEY (debt_id) REFERENCES debts(id) ON DELETE CASCADE
);

INSERT INTO debts 
  (id, title, description, `system`, component, type, assignee_name, assignee_role, status, found_in, impact, risk, effort, score, created_at, updated_at) 
VALUES
  ('d_01', 'Senha do banco de dados fixa no código', 'A senha de conexão está escrita direto no arquivo de configuração. Mover para variáveis de ambiente.', 'API de Pagamentos', 'config/database', 'Segurança', 'Ana Souza', 'Backend', 'A fazer', 'TODO no código', 5, 5, 1, 100, '2026-12-08 18:00:00', '2026-12-08 18:00:00'),
  ('d_02', 'Biblioteca desatualizada', 'O que é e o que pode causar', 'Checkout', 'cupons', 'Testes', 'Ana Souza', 'Backend', 'A fazer', 'Código', 4, 3, 2, 65, '2026-12-08 19:00:00', '2026-12-08 19:00:00');

INSERT INTO debt_references (debt_id, url) VALUES
  ('d_01', 'https://github.com'),
  ('d_02', 'https://github.com'),
  ('d_02', 'https://cleanstack.dev');
  
 