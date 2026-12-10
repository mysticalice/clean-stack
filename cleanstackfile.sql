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
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  resolved_at DATETIME NULL
);

CREATE TABLE debt_references (
  debt_id VARCHAR(50) NOT NULL,
  url VARCHAR(255) NOT NULL,
  CONSTRAINT fk_debt_references FOREIGN KEY (debt_id) REFERENCES debts(id) ON DELETE CASCADE
);

-- dividas mockup para o banco mostrar algo bacana 
INSERT INTO debts 
  (id, title, description, `system`, component, type, assignee_name, assignee_role, status, found_in, impact, risk, effort, score, created_at, updated_at, resolved_at) 
VALUES
  -- CRÍTICA (80-100)
  ('d_01', 'Senha do banco de dados fixa no código', 'A senha de conexão está escrita direto no arquivo de configuração. Mover para variáveis de ambiente.', 'API de Pagamentos', 'config/database', 'Segurança', 'Ana Souza', 'Backend', 'A fazer', 'TODO no código', 5, 5, 1, 100, '2026-12-08 18:00:00', '2026-12-08 18:00:00', NULL),
  ('d_02', 'Falha de idempotência na cobrança via Pix', 'Retentativas de webhook podem gerar cobrança duplicada se o lock falhar.', 'API de Pagamentos', 'pix/webhook', 'Segurança', 'Bruno Lima', 'Tech Lead', 'Em andamento', 'Monitoramento', 5, 4, 2, 85, '2026-11-20 10:15:00', '2026-12-05 14:00:00', NULL),
  ('d_03', 'Query sem índice na tabela de transações', 'Lentidão severa no fechamento diário (+90 dias aberta).', 'API de Pagamentos', 'transactions/repo', 'Desempenho', 'Ana Souza', 'Backend', 'A fazer', 'Monitoramento', 5, 4, 3, 80, '2026-08-15 09:00:00', '2026-08-15 09:00:00', NULL),

  -- ALTA (60-79)
  ('d_04', 'Biblioteca desatualizada no cálculo de desconto', 'O que é e o que pode causar em dependências críticas.', 'Checkout', 'cupons', 'Dependência', 'Ana Souza', 'Backend', 'A fazer', 'Código', 4, 3, 2, 65, '2026-12-01 19:00:00', '2026-12-01 19:00:00', NULL),
  ('d_05', 'Falta de circuit breaker na consulta de frete', 'Queda na transportadora trava toda a finalização do carrinho.', 'Checkout', 'shipping/client', 'Arquitetura', 'Carla Dias', 'Full Stack', 'Em andamento', 'Auditoria', 4, 4, 4, 65, '2026-10-10 11:30:00', '2026-11-28 16:20:00', NULL),
  ('d_06', 'Cobertura de testes abaixo de 30% no fluxo de estorno', NULL, 'API de Pagamentos', 'refunds', 'Testes', NULL, NULL, 'A fazer', 'Code review', 4, 3, 3, 60, '2026-09-12 14:45:00', '2026-09-12 14:45:00', NULL),
  ('d_07', 'Memory leak na geração de PDFs de extrato mensal', 'Container reinicia por OOM quando cliente exporta mais de 1 ano.', 'Relatórios', 'pdf/exporter', 'Desempenho', 'Bruno Lima', 'Tech Lead', 'Concluída', 'Ticket', 4, 4, 2, 75, '2026-10-05 08:20:00', '2026-11-25 17:10:00', '2026-11-25 17:10:00'),

  -- MÉDIA (40-59)
  ('d_08', 'Logs sem correlationId entre microsserviços', 'Dificulta rastrear erros reportados pelo suporte.', 'API de Pagamentos', NULL, 'Observabilidade', 'Ana Souza', 'Backend', 'A fazer', 'Suporte', 3, 3, 2, 55, '2026-11-02 13:10:00', '2026-11-02 13:10:00', NULL),
  ('d_09', 'Acoplamento forte no componente de resumo do carrinho', NULL, 'Checkout', 'cart/summary', 'Código', 'Carla Dias', 'Full Stack', 'A fazer', NULL, 3, 3, 3, 50, '2026-09-01 10:00:00', '2026-09-01 10:00:00', NULL),
  ('d_10', 'Validação de CPF duplicada no frontend e backend', 'Regras divergentes causam rejeição silenciosa no cadastro.', 'Portal do Cliente', 'profile/form', 'Código', 'Carla Dias', 'Full Stack', 'Em andamento', 'Code review', 3, 2, 2, 45, '2026-11-14 15:40:00', '2026-12-02 09:30:00', NULL),
  ('d_11', 'Ausência de métricas de tempo de resposta no painel BI', 'Falta instrumentação Prometheus nos endpoints de agregação.', 'Relatórios', 'metrics', 'Observabilidade', NULL, NULL, 'A fazer', 'TODO no código', 3, 2, 3, 40, '2026-07-22 16:00:00', '2026-07-22 16:00:00', NULL),

  -- BAIXA (20-39)
  ('d_12', 'Documentação desatualizada da API de parceiros', 'Exemplos de payload ainda refletem a versão antiga.', 'Portal do Cliente', 'docs/api', 'Documentação', 'Bruno Lima', 'Tech Lead', 'Concluída', 'Ticket', 2, 2, 1, 40, '2026-08-10 11:00:00', '2026-09-18 14:20:00', '2026-09-18 14:20:00'),
  ('d_13', 'Componentes legados usando biblioteca de ícones antiga', NULL, 'Portal do Cliente', NULL, 'Dependência', NULL, NULL, 'A fazer', NULL, 2, 2, 3, 30, '2026-08-03 09:50:00', '2026-08-03 09:50:00', NULL),
  ('d_14', 'Falta de testes unitários nos formatadores de moeda', 'Cobrir casos de arredondamento em centavos.', 'Checkout', 'utils/currency', 'Testes', 'Carla Dias', 'Full Stack', 'Concluída', 'Código', 2, 2, 4, 25, '2026-09-25 10:30:00', '2026-10-14 18:00:00', '2026-10-14 18:00:00'),

  -- MÍNIMA (0-19)
  ('d_15', 'Nomes antigos nas pastas de estilos', 'As pastas ainda usam o nome anterior do design system.', 'Portal do Cliente', 'styles', 'Código', 'Carla Dias', 'Full Stack', 'Concluída', 'Código', 1, 1, 3, 10, '2026-11-12 10:00:00', '2026-12-04 15:25:00', '2026-12-04 15:25:00');

INSERT INTO debt_references (debt_id, url) VALUES
  ('d_01', 'https://github.com'),
  ('d_01', 'src/config/database.ts:12'),
  ('d_02', 'https://cleanstack.dev'),
  ('d_04', 'https://github.com'),
  ('d_04', 'src/checkout/coupons.ts:88'),
  ('d_05', 'src/shipping/client.ts:45'),
  ('d_07', 'https://cleanstack.dev'),
  ('d_10', 'src/features/profile/validators.ts:19');
 