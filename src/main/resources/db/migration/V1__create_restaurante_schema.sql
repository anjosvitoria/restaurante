CREATE TABLE restaurante(
    id BIGSERIAL PRIMARY KEY,
    numero INTEGER NOT NULL UNIQUE,
    descriacao VARCHAR(100),
    caacidade INTEGER NOT NULL DEFAULT 4,
    status VARCHAR(20) NOT NULL DEFAULT 'LIVRE',
    CHECK (status IN ('LIVRE', 'OCUPADO', 'RESERVADO', 'INATIVA'))
);

CREATE TABLE categorias_produtos(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    ativa BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE produtos(
    id BIGSERIAL PRIMARY KEY,
    categorias_id BIGINT NOT NULL REFERENCES categorias_produtos(id),
    nome VARCHAR(150) NOT NULL,
    preco NUMERIC(10, 2) NOT NULL CHECK (preco >= 0),
    disponivel BOOLEAN NOT NULL DEFAULT TRUE,
    tempo_preparo_minutos INTERGER,
    criado_em TIMESTAMP WITH TIME ZONE DEFAULT CURRENT_TIMESTAMP,
    atualizado_em TIMESTAMP
);


