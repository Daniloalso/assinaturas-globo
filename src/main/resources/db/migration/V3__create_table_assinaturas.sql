CREATE TABLE assinaturas (
     id UUID PRIMARY KEY,
     usuario_id UUID NOT NULL,
     plano_id BIGINT NOT NULL,
     valor_contratado NUMERIC(10,2) NOT NULL,
     data_inicio DATE NOT NULL,
     data_expiracao DATE NOT NULL,
     data_cancelamento DATE,
     status VARCHAR(20) NOT NULL,
     tentativas_renovacao INT NOT NULL DEFAULT 0,
     version BIGINT NOT NULL,
     CONSTRAINT fk_assinatura_plano
         FOREIGN KEY (plano_id)
             REFERENCES plano(id),
     CONSTRAINT fk_usuario
         FOREIGN KEY (usuario_id)
             REFERENCES usuarios(id)
);

-- Índice para performance
CREATE INDEX idx_assinaturas_usuario_id
    ON assinaturas (usuario_id);

-- Índice parcial para garantir apenas 1 assinatura ATIVA por usuário
CREATE UNIQUE INDEX uk_assinaturas_ativa_usuario_ativa
    ON assinaturas (usuario_id)
    WHERE status = 'ATIVA';