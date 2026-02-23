CREATE TABLE usuarios (
     id UUID PRIMARY KEY,
     nome VARCHAR(100) NOT NULL,
     email VARCHAR(100) NOT NULL,
     senha VARCHAR(20) NOT NULL,
     data_nascimento DATE NOT NULL,
     data_cadastro DATE NOT NULL
);

-- Índice parcial para garantir um unico e-mail cadastrado
CREATE UNIQUE INDEX uk_usuario_ativa
    ON usuarios(email);